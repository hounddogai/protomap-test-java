package com.acme.finance.closeops.consolidation.consolidationprofile;

public final class ConsolidationTiers {
    private ConsolidationTiers() {}

    /** Starts a consolidation tier in status proposed. */
    public static ConsolidationTier newConsolidationTier(String code, String name) {
        return new ConsolidationTier(code, name, 0, "", 0.0, 0, "", "", ConsolidationTierStatus.PROPOSED);
    }
}
