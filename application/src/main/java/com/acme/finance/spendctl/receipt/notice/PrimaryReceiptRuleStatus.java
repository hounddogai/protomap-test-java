package com.acme.finance.spendctl.receipt.notice;

/** Where a primary receipt rule is in its life cycle. */
public enum PrimaryReceiptRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryReceiptRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
