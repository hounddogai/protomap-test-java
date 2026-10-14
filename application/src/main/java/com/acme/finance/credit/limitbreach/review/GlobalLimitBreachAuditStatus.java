package com.acme.finance.credit.limitbreach.review;

/** Where a global limit breach audit is in its life cycle. */
public enum GlobalLimitBreachAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalLimitBreachAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
