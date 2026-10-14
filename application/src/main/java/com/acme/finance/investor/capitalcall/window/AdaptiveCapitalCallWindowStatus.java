package com.acme.finance.investor.capitalcall.window;

/** Where a adaptive capital call window is in its life cycle. */
public enum AdaptiveCapitalCallWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveCapitalCallWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
