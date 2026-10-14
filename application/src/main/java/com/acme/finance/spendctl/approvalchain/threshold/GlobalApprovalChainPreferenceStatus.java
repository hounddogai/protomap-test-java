package com.acme.finance.spendctl.approvalchain.threshold;

/** Where a global approval chain preference is in its life cycle. */
public enum GlobalApprovalChainPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalApprovalChainPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
