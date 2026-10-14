package com.acme.finance.taxops.taxreturn.audit;

import java.util.HashMap;

public final class DefaultTaxReturnBaselines {
    private DefaultTaxReturnBaselines() {}

    /** Starts a default tax return baseline in status created. */
    public static DefaultTaxReturnBaseline newDefaultTaxReturnBaseline(String code, String label) {
        return new DefaultTaxReturnBaseline(
                code,
                label,
                new HashMap<>(),
                "",
                "",
                0.0,
                DefaultTaxReturnBaselineStatus.CREATED);
    }
}
