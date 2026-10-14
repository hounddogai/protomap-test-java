package com.acme.finance.closeops.accrual.ledger;

/** Where a capped accrual rule is in its life cycle. */
public enum CappedAccrualRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedAccrualRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
