package com.acme.finance.spendctl.approvalchain.forecast;

/** Where a approval chain forecast is in its life cycle. */
public enum ApprovalChainForecastStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ApprovalChainForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
