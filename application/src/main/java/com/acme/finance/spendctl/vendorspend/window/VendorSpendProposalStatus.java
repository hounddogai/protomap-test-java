package com.acme.finance.spendctl.vendorspend.window;

/** Where a vendor spend proposal is in its life cycle. */
public enum VendorSpendProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
