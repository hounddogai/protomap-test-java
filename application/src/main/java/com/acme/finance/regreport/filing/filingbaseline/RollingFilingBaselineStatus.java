package com.acme.finance.regreport.filing.filingbaseline;

/** Where a rolling filing baseline is in its life cycle. */
public enum RollingFilingBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingFilingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
