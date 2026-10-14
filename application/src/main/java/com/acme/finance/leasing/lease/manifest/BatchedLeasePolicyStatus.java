package com.acme.finance.leasing.lease.manifest;

/** Where a batched lease policy is in its life cycle. */
public enum BatchedLeasePolicyStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedLeasePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
