package com.acme.finance.spendctl.approvalchain.chainquota;

/** Where a strict approval chain quota is in its life cycle. */
public enum StrictApprovalChainQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictApprovalChainQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
