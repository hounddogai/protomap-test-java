package com.acme.finance.spendctl.policybreach.forecast;

import java.util.HashMap;

public final class CappedPolicyBreachAdjustments {
    private CappedPolicyBreachAdjustments() {}

    /** Starts a capped policy breach adjustment in status draft. */
    public static CappedPolicyBreachAdjustment newCappedPolicyBreachAdjustment(String code, String label) {
        return new CappedPolicyBreachAdjustment(
                code,
                label,
                new HashMap<>(),
                0,
                0.0,
                CappedPolicyBreachAdjustmentStatus.DRAFT);
    }
}
