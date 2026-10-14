package com.acme.finance.taxops.withholding.rule;

public final class WithholdingRules {
    private WithholdingRules() {}

    /** Starts a withholding rule in status proposed. */
    public static WithholdingRule newWithholdingRule(String code, String title) {
        return new WithholdingRule(
                code,
                title,
                0,
                0.0,
                "",
                0.0,
                false,
                0.0,
                false,
                "",
                0,
                WithholdingRuleStatus.PROPOSED);
    }
}
