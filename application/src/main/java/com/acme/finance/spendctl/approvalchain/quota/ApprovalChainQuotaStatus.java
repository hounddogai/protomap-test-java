package com.acme.finance.spendctl.approvalchain.quota;

/** Where a approval chain quota is in its life cycle. */
public enum ApprovalChainQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
