package com.acme.finance.spendctl.receipt.request;

/** Where a regional receipt rule is in its life cycle. */
public enum RegionalReceiptRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalReceiptRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
