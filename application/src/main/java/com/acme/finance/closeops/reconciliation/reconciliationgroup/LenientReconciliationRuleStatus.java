package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** Where a lenient reconciliation rule is in its life cycle. */
public enum LenientReconciliationRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientReconciliationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
