package com.acme.finance.leasing.rightofuse.preference;

/** Where a legacy right of use preference is in its life cycle. */
public enum LegacyRightOfUsePreferenceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyRightOfUsePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
