package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** Where a statutory return record is in its life cycle. */
public enum StatutoryReturnRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StatutoryReturnRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
