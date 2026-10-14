package com.acme.finance.leasing.lease.entry;

public final class WeightedLeaseCheckpoints {
    private WeightedLeaseCheckpoints() {}

    /** Starts a weighted lease checkpoint in status planned. */
    public static WeightedLeaseCheckpoint newWeightedLeaseCheckpoint(String code, String title) {
        return new WeightedLeaseCheckpoint(
                code,
                title,
                "",
                "",
                "",
                0.0,
                0.0,
                0.0,
                WeightedLeaseCheckpointStatus.PLANNED);
    }
}
