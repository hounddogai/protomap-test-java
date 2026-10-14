package com.acme.finance.regreport.statutoryreturn.digest;

/** Where a regional statutory return target is in its life cycle. */
public enum RegionalStatutoryReturnTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalStatutoryReturnTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
