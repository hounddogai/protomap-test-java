package com.acme.finance.investor.commitment.proposal;

/** Where a lenient commitment bundle is in its life cycle. */
public enum LenientCommitmentBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientCommitmentBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
