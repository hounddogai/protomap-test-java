package com.acme.finance.spendctl.vendorspend.spendvariance;

/** Where a fallback vendor spend segment is in its life cycle. */
public enum FallbackVendorSpendSegmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackVendorSpendSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
