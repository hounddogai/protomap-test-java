package com.acme.finance.leasing.lease.checkpoint;

/** One step of the lease checkpoint calculation. */
public interface LeaseCheckpointModifier {
    String describe();

    double adjust(LeaseCheckpoint item, double value);
}
