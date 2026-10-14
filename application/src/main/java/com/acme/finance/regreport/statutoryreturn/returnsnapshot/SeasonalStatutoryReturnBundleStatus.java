package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** Where a seasonal statutory return bundle is in its life cycle. */
public enum SeasonalStatutoryReturnBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalStatutoryReturnBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
