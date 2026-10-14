package com.acme.finance.spendctl.approvalchain.chainoverride;

/** Where a lenient approval chain slot is in its life cycle. */
public enum LenientApprovalChainSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientApprovalChainSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
