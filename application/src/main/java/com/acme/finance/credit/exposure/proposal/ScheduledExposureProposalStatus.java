package com.acme.finance.credit.exposure.proposal;

/** Where a scheduled exposure proposal is in its life cycle. */
public enum ScheduledExposureProposalStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledExposureProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
