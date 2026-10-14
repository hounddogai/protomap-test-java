package com.acme.finance.spendctl.purchasecard.profile;

/** Where a purchase card profile is in its life cycle. */
public enum PurchaseCardProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PurchaseCardProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
