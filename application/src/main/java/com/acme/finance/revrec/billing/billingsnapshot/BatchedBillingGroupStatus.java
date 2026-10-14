package com.acme.finance.revrec.billing.billingsnapshot;

/** Where a batched billing group is in its life cycle. */
public enum BatchedBillingGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedBillingGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
