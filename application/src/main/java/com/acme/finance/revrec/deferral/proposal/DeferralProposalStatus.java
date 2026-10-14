package com.acme.finance.revrec.deferral.proposal;

/** Where a deferral proposal is in its life cycle. */
public enum DeferralProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DeferralProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
