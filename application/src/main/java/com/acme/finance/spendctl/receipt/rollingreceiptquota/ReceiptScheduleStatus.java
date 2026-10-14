package com.acme.finance.spendctl.receipt.rollingreceiptquota;

/** Where a receipt schedule is in its life cycle. */
public enum ReceiptScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReceiptScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
