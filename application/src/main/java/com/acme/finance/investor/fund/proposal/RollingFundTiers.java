package com.acme.finance.investor.fund.proposal;

import java.util.HashMap;

public final class RollingFundTiers {
    private RollingFundTiers() {}

    /** Starts a rolling fund tier in status new. */
    public static RollingFundTier newRollingFundTier(String code, String title) {
        return new RollingFundTier(
                code,
                title,
                0,
                0.0,
                "",
                "",
                "",
                new HashMap<>(),
                0.0,
                "",
                0,
                RollingFundTierStatus.NEW);
    }
}
