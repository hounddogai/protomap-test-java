package com.acme.finance.taxops.nexus.score;

/** One step of the nexus score calculation. */
public interface NexusScoreFactor {
    String describe();

    double adjust(NexusScore item, double value);
}
