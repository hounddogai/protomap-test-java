package com.acme.finance.taxops.taxreturn.score;

public final class TaxReturnPolicies {
    private TaxReturnPolicies() {}

    /** Starts a tax return policy in status planned. */
    public static TaxReturnPolicy newTaxReturnPolicy(String code, String title) {
        return new TaxReturnPolicy(code, title, 0.0, false, "", 0, TaxReturnPolicyStatus.PLANNED);
    }
}
