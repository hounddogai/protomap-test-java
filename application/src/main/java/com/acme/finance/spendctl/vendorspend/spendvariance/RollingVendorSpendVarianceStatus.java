package com.acme.finance.spendctl.vendorspend.spendvariance;

/** Where a rolling vendor spend variance is in its life cycle. */
public enum RollingVendorSpendVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingVendorSpendVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
