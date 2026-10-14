package com.acme.finance.regreport.filing.profile;

public final class ManualFilingTiers {
    private ManualFilingTiers() {}

    /** Starts a manual filing tier in status requested. */
    public static ManualFilingTier newManualFilingTier(String code, String name) {
        return new ManualFilingTier(code, name, 0.0, 0, 0, "", 0.0, 0.0, ManualFilingTierStatus.REQUESTED);
    }
}
