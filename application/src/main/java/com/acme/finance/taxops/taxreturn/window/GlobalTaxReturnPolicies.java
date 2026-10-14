package com.acme.finance.taxops.taxreturn.window;

public final class GlobalTaxReturnPolicies {
    private GlobalTaxReturnPolicies() {}

    /** Starts a global tax return policy in status open. */
    public static GlobalTaxReturnPolicy newGlobalTaxReturnPolicy(String code, String name) {
        return new GlobalTaxReturnPolicy(code, name, 0.0, 0, 0.0, false, GlobalTaxReturnPolicyStatus.OPEN);
    }
}
