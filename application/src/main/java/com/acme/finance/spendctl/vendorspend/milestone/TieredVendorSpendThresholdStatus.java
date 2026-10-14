package com.acme.finance.spendctl.vendorspend.milestone;

/** Where a tiered vendor spend threshold is in its life cycle. */
public enum TieredVendorSpendThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TieredVendorSpendThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
