package com.acme.finance.spendctl.vendorspend.bundle;

/** Where a fallback vendor spend forecast is in its life cycle. */
public enum FallbackVendorSpendForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackVendorSpendForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
