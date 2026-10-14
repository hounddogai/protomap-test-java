package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;

public final class WeightedSweepVariances {
    private WeightedSweepVariances() {}

    /** Starts a weighted sweep variance in status requested. */
    public static WeightedSweepVariance newWeightedSweepVariance(String code, String title) {
        return new WeightedSweepVariance(
                code,
                title,
                0,
                0.0,
                "",
                new ArrayList<>(),
                "",
                "",
                0.0,
                false,
                0,
                WeightedSweepVarianceStatus.REQUESTED);
    }
}
