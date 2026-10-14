package com.acme.finance.closeops.periodclose.variance;

public final class PeriodCloseBatches {
    private PeriodCloseBatches() {}

    /** Starts a period close batch in status proposed. */
    public static PeriodCloseBatch newPeriodCloseBatch(String code, String name) {
        return new PeriodCloseBatch(
                code,
                name,
                "",
                0,
                0,
                0,
                0.0,
                0.0,
                0.0,
                false,
                0.0,
                PeriodCloseBatchStatus.PROPOSED);
    }
}
