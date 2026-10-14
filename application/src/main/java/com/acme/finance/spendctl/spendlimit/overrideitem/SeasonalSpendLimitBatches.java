package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.HashMap;

public final class SeasonalSpendLimitBatches {
    private SeasonalSpendLimitBatches() {}

    /** Starts a seasonal spend limit batch in status requested. */
    public static SeasonalSpendLimitBatch newSeasonalSpendLimitBatch(String code, String label) {
        return new SeasonalSpendLimitBatch(
                code,
                label,
                new HashMap<>(),
                "",
                0.0,
                "",
                0.0,
                SeasonalSpendLimitBatchStatus.REQUESTED);
    }
}
