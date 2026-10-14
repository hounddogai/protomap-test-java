package com.acme.finance.credit.creditline.linegroup;

/** Where a lenient credit line group is in its life cycle. */
public enum LenientCreditLineGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientCreditLineGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
