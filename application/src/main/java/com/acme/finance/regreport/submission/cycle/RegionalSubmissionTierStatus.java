package com.acme.finance.regreport.submission.cycle;

/** Where a regional submission tier is in its life cycle. */
public enum RegionalSubmissionTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalSubmissionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
