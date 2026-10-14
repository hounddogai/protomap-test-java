package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** Where a sweep agreement is in its life cycle. */
public enum SweepAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SweepAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
