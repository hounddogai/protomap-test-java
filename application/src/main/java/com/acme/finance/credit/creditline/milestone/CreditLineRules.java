package com.acme.finance.credit.creditline.milestone;

public final class CreditLineRules {
    private CreditLineRules() {}

    /** Starts a credit line rule in status created. */
    public static CreditLineRule newCreditLineRule(String code, String name) {
        return new CreditLineRule(code, name, 0.0, 0.0, "", 0, 0.0, 0, "", "", 0, CreditLineRuleStatus.CREATED);
    }
}
