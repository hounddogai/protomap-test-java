package com.acme.finance.revrec.deferral.schedule;

/** Where a global deferral batch is in its life cycle. */
public enum GlobalDeferralBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalDeferralBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
