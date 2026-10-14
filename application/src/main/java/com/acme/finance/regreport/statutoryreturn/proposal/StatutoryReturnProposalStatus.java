package com.acme.finance.regreport.statutoryreturn.proposal;

/** Where a statutory return proposal is in its life cycle. */
public enum StatutoryReturnProposalStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StatutoryReturnProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
