package com.acme.finance.leasing.amortization.policy;

public final class RegionalAmortizationProfiles {
    private RegionalAmortizationProfiles() {}

    /** Starts a regional amortization profile in status open. */
    public static RegionalAmortizationProfile newRegionalAmortizationProfile(String code, String name) {
        return new RegionalAmortizationProfile(
                code,
                name,
                "",
                "",
                0,
                0,
                0.0,
                false,
                0.0,
                RegionalAmortizationProfileStatus.OPEN);
    }
}
