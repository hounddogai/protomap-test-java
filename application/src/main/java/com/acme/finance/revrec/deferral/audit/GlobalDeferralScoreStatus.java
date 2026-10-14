package com.acme.finance.revrec.deferral.audit;

/** Where a global deferral score is in its life cycle. */
public enum GlobalDeferralScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalDeferralScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
