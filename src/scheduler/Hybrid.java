package scheduler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Hybrid {

    public void execute(List<Process> processes) {

        List<Process> shortJobs = new ArrayList<>();
        List<Process> longJobs = new ArrayList<>();

        for (Process p : processes) {
            if (p.burstTime <= 3) {
                shortJobs.add(p);
            } else {
                longJobs.add(p);
            }
        }

        Collections.sort(shortJobs, Comparator.comparingInt(p -> p.burstTime));

        int currentTime = 0;

        for (Process p : shortJobs) {
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            p.waitingTime = currentTime - p.arrivalTime;
            currentTime += p.burstTime;
            p.turnaroundTime = p.waitingTime + p.burstTime;
        }

        for (Process p : longJobs) {
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            p.waitingTime = currentTime - p.arrivalTime;
            currentTime += p.burstTime;
            p.turnaroundTime = p.waitingTime + p.burstTime;
        }
    }
}