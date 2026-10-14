package com.acme.finance.spendctl.policybreach.breachwindow;

/** Where a legacy policy breach summary is in its life cycle. */
public enum LegacyPolicyBreachSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyPolicyBreachSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
