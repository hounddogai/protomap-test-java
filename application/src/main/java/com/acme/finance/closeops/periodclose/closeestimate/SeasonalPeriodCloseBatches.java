package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;

public final class SeasonalPeriodCloseBatches {
    private SeasonalPeriodCloseBatches() {}

    /** Starts a seasonal period close batch in status created. */
    public static SeasonalPeriodCloseBatch newSeasonalPeriodCloseBatch(String code, String title) {
        return new SeasonalPeriodCloseBatch(
                code,
                title,
                "",
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                SeasonalPeriodCloseBatchStatus.CREATED);
    }
}
