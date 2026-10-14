package com.acme.finance.investor.nav.threshold;

/** Where a nav template is in its life cycle. */
public enum NavTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    NavTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
