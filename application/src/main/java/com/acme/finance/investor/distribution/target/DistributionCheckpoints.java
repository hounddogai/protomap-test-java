package com.acme.finance.investor.distribution.target;

import java.util.HashMap;

public final class DistributionCheckpoints {
    private DistributionCheckpoints() {}

    /** Starts a distribution checkpoint in status created. */
    public static DistributionCheckpoint newDistributionCheckpoint(String code, String label) {
        return new DistributionCheckpoint(code, label, 0.0, 0.0, new HashMap<>(), DistributionCheckpointStatus.CREATED);
    }
}
