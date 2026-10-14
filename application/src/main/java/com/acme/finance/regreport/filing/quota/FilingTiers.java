package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;

public final class FilingTiers {
    private FilingTiers() {}

    /** Starts a filing tier in status proposed. */
    public static FilingTier newFilingTier(String code, String name) {
        return new FilingTier(
                code,
                name,
                0,
                0,
                false,
                0,
                0.0,
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                FilingTierStatus.PROPOSED);
    }
}
