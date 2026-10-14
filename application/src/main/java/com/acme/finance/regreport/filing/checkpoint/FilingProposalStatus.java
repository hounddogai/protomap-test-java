package com.acme.finance.regreport.filing.checkpoint;

/** Where a filing proposal is in its life cycle. */
public enum FilingProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FilingProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
