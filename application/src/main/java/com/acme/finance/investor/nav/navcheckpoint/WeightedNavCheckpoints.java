package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;

public final class WeightedNavCheckpoints {
    private WeightedNavCheckpoints() {}

    /** Starts a weighted nav checkpoint in status open. */
    public static WeightedNavCheckpoint newWeightedNavCheckpoint(String code, String label) {
        return new WeightedNavCheckpoint(
                code,
                label,
                "",
                0.0,
                "",
                new ArrayList<>(),
                "",
                false,
                false,
                0.0,
                WeightedNavCheckpointStatus.OPEN);
    }
}
