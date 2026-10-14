package com.acme.finance.fpna.driver.claim;

import java.util.HashMap;

public final class SeasonalDriverVariances {
    private SeasonalDriverVariances() {}

    /** Starts a seasonal driver variance in status planned. */
    public static SeasonalDriverVariance newSeasonalDriverVariance(String code, String title) {
        return new SeasonalDriverVariance(
                code,
                title,
                new HashMap<>(),
                0,
                0,
                "",
                "",
                0,
                0.0,
                SeasonalDriverVarianceStatus.PLANNED);
    }
}
