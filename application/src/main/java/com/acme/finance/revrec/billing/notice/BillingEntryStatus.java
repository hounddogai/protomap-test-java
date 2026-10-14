package com.acme.finance.revrec.billing.notice;

/** Where a billing entry is in its life cycle. */
public enum BillingEntryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BillingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
