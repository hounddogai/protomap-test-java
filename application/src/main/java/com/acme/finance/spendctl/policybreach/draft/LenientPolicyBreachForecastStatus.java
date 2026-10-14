package com.acme.finance.spendctl.policybreach.draft;

/** Where a lenient policy breach forecast is in its life cycle. */
public enum LenientPolicyBreachForecastStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientPolicyBreachForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
