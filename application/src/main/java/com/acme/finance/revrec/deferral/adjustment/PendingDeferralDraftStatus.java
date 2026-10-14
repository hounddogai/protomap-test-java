package com.acme.finance.revrec.deferral.adjustment;

/** Where a pending deferral draft is in its life cycle. */
public enum PendingDeferralDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingDeferralDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
