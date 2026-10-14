package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;

public final class StrictDriverTiers {
    private StrictDriverTiers() {}

    /** Starts a strict driver tier in status new. */
    public static StrictDriverTier newStrictDriverTier(String code, String name) {
        return new StrictDriverTier(
                code,
                name,
                false,
                new ArrayList<>(),
                "",
                "",
                0.0,
                0.0,
                "",
                0.0,
                StrictDriverTierStatus.NEW);
    }
}
