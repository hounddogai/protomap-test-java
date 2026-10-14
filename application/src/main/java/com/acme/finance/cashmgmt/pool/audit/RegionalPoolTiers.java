package com.acme.finance.cashmgmt.pool.audit;

public final class RegionalPoolTiers {
    private RegionalPoolTiers() {}

    /** Starts a regional pool tier in status new. */
    public static RegionalPoolTier newRegionalPoolTier(String code, String label) {
        return new RegionalPoolTier(code, label, 0, 0.0, "", 0.0, 0.0, "", "", RegionalPoolTierStatus.NEW);
    }
}
