package com.acme.finance.taxops.taxreturn.review;

/** Where a tax return bundle is in its life cycle. */
public enum TaxReturnBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxReturnBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
