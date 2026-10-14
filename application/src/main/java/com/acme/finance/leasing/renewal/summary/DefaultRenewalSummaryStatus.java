package com.acme.finance.leasing.renewal.summary;

/** Where a default renewal summary is in its life cycle. */
public enum DefaultRenewalSummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultRenewalSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
