package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;

public final class RollingDriverTiers {
    private RollingDriverTiers() {}

    /** Starts a rolling driver tier in status created. */
    public static RollingDriverTier newRollingDriverTier(String code, String title) {
        return new RollingDriverTier(
                code,
                title,
                0,
                "",
                "",
                new ArrayList<>(),
                false,
                false,
                RollingDriverTierStatus.CREATED);
    }
}
