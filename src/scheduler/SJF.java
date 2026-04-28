package scheduler;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SJF {

    public void execute(List<Process> processes) {
        Collections.sort(processes, Comparator.comparingInt(p -> p.burstTime));

        int currentTime = 0;

        for (Process p : processes) {
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            p.waitingTime = currentTime - p.arrivalTime;
            currentTime += p.burstTime;
            p.turnaroundTime = p.waitingTime + p.burstTime;
        }
    }
}