package com.acme.finance.spendctl.approvalchain.overrideitem;

/** Where a approval chain preference is in its life cycle. */
public enum ApprovalChainPreferenceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
