package com.acme.finance.spendctl.receipt.rule;

/** Where a receipt rule is in its life cycle. */
public enum ReceiptRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReceiptRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
