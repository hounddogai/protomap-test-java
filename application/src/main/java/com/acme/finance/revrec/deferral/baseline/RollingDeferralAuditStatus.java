package com.acme.finance.revrec.deferral.baseline;

/** Where a rolling deferral audit is in its life cycle. */
public enum RollingDeferralAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingDeferralAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
