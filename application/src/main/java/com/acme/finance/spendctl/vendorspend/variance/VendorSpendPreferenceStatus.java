package com.acme.finance.spendctl.vendorspend.variance;

/** Where a vendor spend preference is in its life cycle. */
public enum VendorSpendPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    VendorSpendPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
