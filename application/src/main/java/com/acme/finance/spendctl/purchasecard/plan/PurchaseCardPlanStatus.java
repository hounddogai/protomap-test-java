package com.acme.finance.spendctl.purchasecard.plan;

/** Where a purchase card plan is in its life cycle. */
public enum PurchaseCardPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PurchaseCardPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
