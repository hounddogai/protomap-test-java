package com.acme.finance.spendctl.vendorspend.audit;

/** Where a vendor spend audit is in its life cycle. */
public enum VendorSpendAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
