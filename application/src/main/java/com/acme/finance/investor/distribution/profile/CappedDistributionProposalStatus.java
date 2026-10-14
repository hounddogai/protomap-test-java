package com.acme.finance.investor.distribution.profile;

/** Where a capped distribution proposal is in its life cycle. */
public enum CappedDistributionProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedDistributionProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
