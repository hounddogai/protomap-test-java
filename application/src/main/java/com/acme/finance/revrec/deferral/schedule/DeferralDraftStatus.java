package com.acme.finance.revrec.deferral.schedule;

/** Where a deferral draft is in its life cycle. */
public enum DeferralDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DeferralDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
