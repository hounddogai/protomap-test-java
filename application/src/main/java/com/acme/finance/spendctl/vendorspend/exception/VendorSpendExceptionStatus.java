package com.acme.finance.spendctl.vendorspend.exception;

/** Where a vendor spend exception is in its life cycle. */
public enum VendorSpendExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    VendorSpendExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
