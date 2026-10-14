package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;

public final class StrictTaxReturnPolicies {
    private StrictTaxReturnPolicies() {}

    /** Starts a strict tax return policy in status draft. */
    public static StrictTaxReturnPolicy newStrictTaxReturnPolicy(String code, String title) {
        return new StrictTaxReturnPolicy(
                code,
                title,
                0.0,
                false,
                0,
                false,
                0.0,
                0,
                "",
                new ArrayList<>(),
                "",
                StrictTaxReturnPolicyStatus.DRAFT);
    }
}
