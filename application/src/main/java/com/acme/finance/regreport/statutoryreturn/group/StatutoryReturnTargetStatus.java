package com.acme.finance.regreport.statutoryreturn.group;

/** Where a statutory return target is in its life cycle. */
public enum StatutoryReturnTargetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StatutoryReturnTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
