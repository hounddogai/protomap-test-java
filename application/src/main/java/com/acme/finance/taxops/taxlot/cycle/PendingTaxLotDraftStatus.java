package com.acme.finance.taxops.taxlot.cycle;

/** Where a pending tax lot draft is in its life cycle. */
public enum PendingTaxLotDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingTaxLotDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
