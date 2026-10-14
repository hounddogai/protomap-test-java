package com.acme.finance.spendctl.purchasecard.score;

/** Where a purchase card score is in its life cycle. */
public enum PurchaseCardScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PurchaseCardScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
