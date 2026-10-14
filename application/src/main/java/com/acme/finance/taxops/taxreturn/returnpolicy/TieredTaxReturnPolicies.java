package com.acme.finance.taxops.taxreturn.returnpolicy;

public final class TieredTaxReturnPolicies {
    private TieredTaxReturnPolicies() {}

    /** Starts a tiered tax return policy in status open. */
    public static TieredTaxReturnPolicy newTieredTaxReturnPolicy(String code, String label) {
        return new TieredTaxReturnPolicy(code, label, 0.0, 0, 0, false, TieredTaxReturnPolicyStatus.OPEN);
    }
}
