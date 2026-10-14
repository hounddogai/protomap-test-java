package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;

public final class LenientPolicyBreachTargets {
    private LenientPolicyBreachTargets() {}

    /** Starts a lenient policy breach target in status idle. */
    public static LenientPolicyBreachTarget newLenientPolicyBreachTarget(String code, String name) {
        return new LenientPolicyBreachTarget(
                code,
                name,
                0.0,
                new ArrayList<>(),
                "",
                "",
                0,
                0,
                LenientPolicyBreachTargetStatus.IDLE);
    }
}
