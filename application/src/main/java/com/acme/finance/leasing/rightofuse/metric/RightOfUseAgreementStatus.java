package com.acme.finance.leasing.rightofuse.metric;

/** Where a right of use agreement is in its life cycle. */
public enum RightOfUseAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RightOfUseAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
