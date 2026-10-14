package com.acme.finance.spendctl.vendorspend.window;

/** Where a vendor spend window is in its life cycle. */
public enum VendorSpendWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    VendorSpendWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
