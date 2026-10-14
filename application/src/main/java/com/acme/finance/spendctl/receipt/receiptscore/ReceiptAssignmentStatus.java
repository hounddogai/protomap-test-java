package com.acme.finance.spendctl.receipt.receiptscore;

/** Where a receipt assignment is in its life cycle. */
public enum ReceiptAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReceiptAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
