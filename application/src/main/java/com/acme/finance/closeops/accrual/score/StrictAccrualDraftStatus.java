package com.acme.finance.closeops.accrual.score;

/** Where a strict accrual draft is in its life cycle. */
public enum StrictAccrualDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictAccrualDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
