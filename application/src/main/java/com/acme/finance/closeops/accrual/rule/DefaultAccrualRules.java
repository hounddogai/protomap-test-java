package com.acme.finance.closeops.accrual.rule;

public final class DefaultAccrualRules {
    private DefaultAccrualRules() {}

    /** Starts a default accrual rule in status proposed. */
    public static DefaultAccrualRule newDefaultAccrualRule(String code, String label) {
        return new DefaultAccrualRule(code, label, 0.0, 0.0, 0, false, 0, 0, 0.0, 0, DefaultAccrualRuleStatus.PROPOSED);
    }
}
