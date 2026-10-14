package com.acme.finance.spendctl.purchasecard.adjustment;

/** Where a purchase card adjustment is in its life cycle. */
public enum PurchaseCardAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PurchaseCardAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
