package com.acme.finance.spendctl.approvalchain.variance;

/** Where a global approval chain notice is in its life cycle. */
public enum GlobalApprovalChainNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalApprovalChainNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
