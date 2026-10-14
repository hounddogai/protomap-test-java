package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.HashMap;

public final class SeasonalWithholdingBundles {
    private SeasonalWithholdingBundles() {}

    /** Starts a seasonal withholding bundle in status idle. */
    public static SeasonalWithholdingBundle newSeasonalWithholdingBundle(String code, String title) {
        return new SeasonalWithholdingBundle(
                code,
                title,
                0.0,
                0,
                new HashMap<>(),
                "",
                false,
                0,
                SeasonalWithholdingBundleStatus.IDLE);
    }
}
