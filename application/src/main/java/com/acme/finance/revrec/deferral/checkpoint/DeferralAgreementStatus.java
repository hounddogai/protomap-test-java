package com.acme.finance.revrec.deferral.checkpoint;

/** Where a deferral agreement is in its life cycle. */
public enum DeferralAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DeferralAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
