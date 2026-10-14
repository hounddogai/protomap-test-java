package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.HashMap;

public final class RollingStandalonePriceScores {
    private RollingStandalonePriceScores() {}

    /** Starts a rolling standalone price score in status new. */
    public static RollingStandalonePriceScore newRollingStandalonePriceScore(String code, String name) {
        return new RollingStandalonePriceScore(
                code,
                name,
                0,
                false,
                0.0,
                0.0,
                new HashMap<>(),
                new ArrayList<>(),
                0,
                "",
                RollingStandalonePriceScoreStatus.NEW);
    }
}
