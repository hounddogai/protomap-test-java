package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;

public final class ManualAmortizationProfiles {
    private ManualAmortizationProfiles() {}

    /** Starts a manual amortization profile in status open. */
    public static ManualAmortizationProfile newManualAmortizationProfile(String code, String label) {
        return new ManualAmortizationProfile(
                code,
                label,
                0,
                0,
                "",
                "",
                "",
                0,
                "",
                0.0,
                new ArrayList<>(),
                ManualAmortizationProfileStatus.OPEN);
    }
}
