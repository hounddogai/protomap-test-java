package com.acme.finance.taxops.nexus.checkpoint;

/** One step of the nexus variance calculation. */
public interface NexusVarianceModifier {
    String describe();

    double adjust(NexusVariance item, double value);
}
