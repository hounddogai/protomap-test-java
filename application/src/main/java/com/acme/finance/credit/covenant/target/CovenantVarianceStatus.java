package com.acme.finance.credit.covenant.target;

/** Where a covenant variance is in its life cycle. */
public enum CovenantVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CovenantVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
