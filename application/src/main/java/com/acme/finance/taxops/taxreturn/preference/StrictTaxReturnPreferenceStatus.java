package com.acme.finance.taxops.taxreturn.preference;

/** Where a strict tax return preference is in its life cycle. */
public enum StrictTaxReturnPreferenceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictTaxReturnPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
