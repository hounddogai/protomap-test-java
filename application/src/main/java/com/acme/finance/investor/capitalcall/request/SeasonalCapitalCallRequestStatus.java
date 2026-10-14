package com.acme.finance.investor.capitalcall.request;

/** Where a seasonal capital call request is in its life cycle. */
public enum SeasonalCapitalCallRequestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalCapitalCallRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
