package com.acme.finance.spendctl.approvalchain.checkpoint;

/** Where a approval chain template is in its life cycle. */
public enum ApprovalChainTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
