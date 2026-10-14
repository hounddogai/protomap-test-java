package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.HashMap;

public final class PrimarySweepTiers {
    private PrimarySweepTiers() {}

    /** Starts a primary sweep tier in status idle. */
    public static PrimarySweepTier newPrimarySweepTier(String code, String label) {
        return new PrimarySweepTier(code, label, new HashMap<>(), 0.0, 0, PrimarySweepTierStatus.IDLE);
    }
}
