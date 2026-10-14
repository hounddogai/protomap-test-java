package com.acme.finance.taxops.taxreturn.draft;

/** Where a tax return rule is in its life cycle. */
public enum TaxReturnRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxReturnRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
