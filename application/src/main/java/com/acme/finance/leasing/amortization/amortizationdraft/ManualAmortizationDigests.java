package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.HashMap;

public final class ManualAmortizationDigests {
    private ManualAmortizationDigests() {}

    /** Starts a manual amortization digest in status proposed. */
    public static ManualAmortizationDigest newManualAmortizationDigest(String code, String title) {
        return new ManualAmortizationDigest(
                code,
                title,
                "",
                0.0,
                new HashMap<>(),
                0,
                false,
                0.0,
                "",
                "",
                "",
                ManualAmortizationDigestStatus.PROPOSED);
    }
}
