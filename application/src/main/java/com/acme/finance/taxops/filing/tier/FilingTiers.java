package com.acme.finance.taxops.filing.tier;

import java.util.HashMap;

public final class FilingTiers {
    private FilingTiers() {}

    /** Starts a filing tier in status proposed. */
    public static FilingTier newFilingTier(String code, String name) {
        return new FilingTier(code, name, 0.0, 0.0, 0.0, 0, "", 0, 0, new HashMap<>(), FilingTierStatus.PROPOSED);
    }
}
