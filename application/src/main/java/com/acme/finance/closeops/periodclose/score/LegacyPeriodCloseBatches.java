package com.acme.finance.closeops.periodclose.score;

public final class LegacyPeriodCloseBatches {
    private LegacyPeriodCloseBatches() {}

    /** Starts a legacy period close batch in status idle. */
    public static LegacyPeriodCloseBatch newLegacyPeriodCloseBatch(String code, String name) {
        return new LegacyPeriodCloseBatch(code, name, "", 0.0, 0, "", 0, 0, "", "", LegacyPeriodCloseBatchStatus.IDLE);
    }
}
