package com.acme.finance.taxops.taxreturn.batch;

/** Where a scheduled tax return proposal is in its life cycle. */
public enum ScheduledTaxReturnProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledTaxReturnProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
