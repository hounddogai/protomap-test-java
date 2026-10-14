package com.acme.finance.regreport.filing.tier;

public final class TieredFilingTiers {
    private TieredFilingTiers() {}

    /** Starts a tiered filing tier in status proposed. */
    public static TieredFilingTier newTieredFilingTier(String code, String title) {
        return new TieredFilingTier(code, title, "", 0, "", 0, 0, 0.0, "", "", 0.0, TieredFilingTierStatus.PROPOSED);
    }
}
