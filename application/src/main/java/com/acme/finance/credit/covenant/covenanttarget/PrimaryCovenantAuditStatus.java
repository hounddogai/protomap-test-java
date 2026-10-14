package com.acme.finance.credit.covenant.covenanttarget;

/** Where a primary covenant audit is in its life cycle. */
public enum PrimaryCovenantAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryCovenantAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
