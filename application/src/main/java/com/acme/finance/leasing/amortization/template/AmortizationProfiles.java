package com.acme.finance.leasing.amortization.template;

public final class AmortizationProfiles {
    private AmortizationProfiles() {}

    /** Starts a amortization profile in status new. */
    public static AmortizationProfile newAmortizationProfile(String code, String label) {
        return new AmortizationProfile(code, label, 0.0, "", 0, "", 0, 0.0, 0, "", AmortizationProfileStatus.NEW);
    }
}
