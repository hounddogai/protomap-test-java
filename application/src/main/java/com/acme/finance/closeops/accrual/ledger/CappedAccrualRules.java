package com.acme.finance.closeops.accrual.ledger;

public final class CappedAccrualRules {
    private CappedAccrualRules() {}

    /** Starts a capped accrual rule in status created. */
    public static CappedAccrualRule newCappedAccrualRule(String code, String name) {
        return new CappedAccrualRule(code, name, 0, "", 0, "", 0.0, 0.0, CappedAccrualRuleStatus.CREATED);
    }
}
