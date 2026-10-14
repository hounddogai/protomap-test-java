package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public final class SeasonalPurchaseCardProfiles {
    private SeasonalPurchaseCardProfiles() {}

    /** Starts a seasonal purchase card profile in status proposed. */
    public static SeasonalPurchaseCardProfile newSeasonalPurchaseCardProfile(String code, String name) {
        return new SeasonalPurchaseCardProfile(code, name, "", 0, "", SeasonalPurchaseCardProfileStatus.PROPOSED);
    }
}
