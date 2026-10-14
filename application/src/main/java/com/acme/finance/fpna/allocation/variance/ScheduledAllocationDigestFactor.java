package com.acme.finance.fpna.allocation.variance;

/** One step of the scheduled allocation digest calculation. */
public interface ScheduledAllocationDigestFactor {
    String describe();

    double adjust(ScheduledAllocationDigest item, double value);
}
