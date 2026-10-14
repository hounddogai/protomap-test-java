package com.acme.finance.credit.covenant.covenanttarget;

public final class WeightedCovenantBatches {
    private WeightedCovenantBatches() {}

    /** Starts a weighted covenant batch in status new. */
    public static WeightedCovenantBatch newWeightedCovenantBatch(String code, String name) {
        return new WeightedCovenantBatch(
                code,
                name,
                "",
                0.0,
                "",
                "",
                false,
                0.0,
                0,
                0.0,
                "",
                WeightedCovenantBatchStatus.NEW);
    }
}
