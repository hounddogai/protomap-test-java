package com.acme.finance.taxops.provision.summary;

/** Where a strict provision summary is in its life cycle. */
public enum StrictProvisionSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictProvisionSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
