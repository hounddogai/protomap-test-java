package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** Where a adaptive purchase card exception is in its life cycle. */
public enum AdaptivePurchaseCardExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptivePurchaseCardExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
