package com.acme.finance.spendctl.purchasecard.tier;

/** Where a purchase card exception is in its life cycle. */
public enum PurchaseCardExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PurchaseCardExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
