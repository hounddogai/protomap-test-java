package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;

public final class SeasonalConsolidationRollups {
    private SeasonalConsolidationRollups() {}

    /** Starts a seasonal consolidation rollup in status open. */
    public static SeasonalConsolidationRollup newSeasonalConsolidationRollup(String code, String title) {
        return new SeasonalConsolidationRollup(
                code,
                title,
                "",
                new ArrayList<>(),
                0,
                0.0,
                0.0,
                false,
                0,
                SeasonalConsolidationRollupStatus.OPEN);
    }
}
