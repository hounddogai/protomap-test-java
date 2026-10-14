package com.acme.finance.closeops.elimination.draft;

/** Where a capped elimination proposal is in its life cycle. */
public enum CappedEliminationProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedEliminationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
