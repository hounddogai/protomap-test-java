package com.acme.finance.leasing.amortization.rule;

import java.util.HashMap;

public final class AmortizationBundles {
    private AmortizationBundles() {}

    /** Starts a amortization bundle in status proposed. */
    public static AmortizationBundle newAmortizationBundle(String code, String name) {
        return new AmortizationBundle(
                code,
                name,
                "",
                "",
                0,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                AmortizationBundleStatus.PROPOSED);
    }
}
