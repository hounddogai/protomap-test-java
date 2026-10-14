package com.acme.finance.taxops.nexus.bundle;

/** One step of the nexus cycle calculation. */
public interface NexusCycleStep {
    String describe();

    double adjust(NexusCycle item, double value);
}
