package com.acme.finance.investor.capitalcall.budget;

/** Where a capital call quota is in its life cycle. */
public enum CapitalCallQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CapitalCallQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
