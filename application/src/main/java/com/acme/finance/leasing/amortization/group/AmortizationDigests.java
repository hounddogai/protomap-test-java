package com.acme.finance.leasing.amortization.group;

import java.util.HashMap;

public final class AmortizationDigests {
    private AmortizationDigests() {}

    /** Starts a amortization digest in status created. */
    public static AmortizationDigest newAmortizationDigest(String code, String name) {
        return new AmortizationDigest(
                code,
                name,
                0,
                0.0,
                0.0,
                "",
                "",
                0,
                new HashMap<>(),
                "",
                0,
                AmortizationDigestStatus.CREATED);
    }
}
