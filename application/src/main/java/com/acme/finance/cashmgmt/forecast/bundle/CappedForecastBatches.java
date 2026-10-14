package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;

public final class CappedForecastBatches {
    private CappedForecastBatches() {}

    /** Starts a capped forecast batch in status proposed. */
    public static CappedForecastBatch newCappedForecastBatch(String code, String name) {
        return new CappedForecastBatch(
                code,
                name,
                0.0,
                0,
                "",
                "",
                "",
                "",
                new ArrayList<>(),
                0,
                "",
                CappedForecastBatchStatus.PROPOSED);
    }
}
