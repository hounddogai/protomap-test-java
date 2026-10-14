package com.acme.finance.spendctl.receipt.score;

/** Where a receipt agreement is in its life cycle. */
public enum ReceiptAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReceiptAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
