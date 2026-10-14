package com.acme.finance.taxops.withholding.withholdingrule;

/** Where a tiered withholding rule is in its life cycle. */
public enum TieredWithholdingRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredWithholdingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
