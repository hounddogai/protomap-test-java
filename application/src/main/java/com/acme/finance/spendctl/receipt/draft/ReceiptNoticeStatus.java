package com.acme.finance.spendctl.receipt.draft;

/** Where a receipt notice is in its life cycle. */
public enum ReceiptNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReceiptNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
