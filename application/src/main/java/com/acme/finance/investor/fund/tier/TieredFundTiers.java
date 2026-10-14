package com.acme.finance.investor.fund.tier;

import java.util.HashMap;

public final class TieredFundTiers {
    private TieredFundTiers() {}

    /** Starts a tiered fund tier in status open. */
    public static TieredFundTier newTieredFundTier(String code, String label) {
        return new TieredFundTier(
                code,
                label,
                "",
                false,
                "",
                "",
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                TieredFundTierStatus.OPEN);
    }
}
