package com.acme.finance.closeops.elimination.eliminationcycle;

public final class LegacyEliminationTiers {
    private LegacyEliminationTiers() {}

    /** Starts a legacy elimination tier in status requested. */
    public static LegacyEliminationTier newLegacyEliminationTier(String code, String name) {
        return new LegacyEliminationTier(code, name, "", 0, false, LegacyEliminationTierStatus.REQUESTED);
    }
}
