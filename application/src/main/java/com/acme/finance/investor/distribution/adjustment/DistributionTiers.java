package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;

public final class DistributionTiers {
    private DistributionTiers() {}

    /** Starts a distribution tier in status created. */
    public static DistributionTier newDistributionTier(String code, String title) {
        return new DistributionTier(code, title, "", "", new ArrayList<>(), 0, 0.0, DistributionTierStatus.CREATED);
    }
}
