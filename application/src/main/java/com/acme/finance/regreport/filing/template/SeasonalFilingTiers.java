package com.acme.finance.regreport.filing.template;

public final class SeasonalFilingTiers {
    private SeasonalFilingTiers() {}

    /** Starts a seasonal filing tier in status draft. */
    public static SeasonalFilingTier newSeasonalFilingTier(String code, String label) {
        return new SeasonalFilingTier(code, label, 0, 0, "", SeasonalFilingTierStatus.DRAFT);
    }
}
