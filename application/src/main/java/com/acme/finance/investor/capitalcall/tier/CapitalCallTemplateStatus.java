package com.acme.finance.investor.capitalcall.tier;

/** Where a capital call template is in its life cycle. */
public enum CapitalCallTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CapitalCallTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
