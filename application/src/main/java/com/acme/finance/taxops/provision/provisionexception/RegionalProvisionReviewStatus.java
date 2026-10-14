package com.acme.finance.taxops.provision.provisionexception;

/** Where a regional provision review is in its life cycle. */
public enum RegionalProvisionReviewStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalProvisionReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
