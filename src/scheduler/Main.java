package scheduler;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Process> processes = new ArrayList<>();

        processes.add(new Process(1, 0, 5));
        processes.add(new Process(2, 1, 3));
        processes.add(new Process(3, 2, 2));

        FCFS fcfs = new FCFS();
        fcfs.execute(processes);

        for (Process p : processes) {
            System.out.println(
                    "P" + p.id +
                            " WT=" + p.waitingTime +
                            " TAT=" + p.turnaroundTime
            );
        }
    }
}