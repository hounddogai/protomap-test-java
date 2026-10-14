package com.acme.finance.taxops.taxreturn.draft;

public final class TaxReturnRules {
    private TaxReturnRules() {}

    /** Starts a tax return rule in status new. */
    public static TaxReturnRule newTaxReturnRule(String code, String label) {
        return new TaxReturnRule(code, label, 0, 0, "", TaxReturnRuleStatus.NEW);
    }
}
