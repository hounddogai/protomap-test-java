package com.acme.finance.spendctl.approvalchain.variance;

/** Where a approval chain exception is in its life cycle. */
public enum ApprovalChainExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
