package com.acme.finance.fpna.driver.proposal;

/** Where a weighted driver proposal is in its life cycle. */
public enum WeightedDriverProposalStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedDriverProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
