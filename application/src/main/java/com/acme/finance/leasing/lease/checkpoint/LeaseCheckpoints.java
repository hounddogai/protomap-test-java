package com.acme.finance.leasing.lease.checkpoint;

public final class LeaseCheckpoints {
    private LeaseCheckpoints() {}

    /** Starts a lease checkpoint in status draft. */
    public static LeaseCheckpoint newLeaseCheckpoint(String code, String name) {
        return new LeaseCheckpoint(code, name, 0.0, 0, 0.0, 0.0, 0, LeaseCheckpointStatus.DRAFT);
    }
}
