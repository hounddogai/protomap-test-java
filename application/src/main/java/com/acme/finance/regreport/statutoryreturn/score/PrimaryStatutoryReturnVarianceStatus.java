package com.acme.finance.regreport.statutoryreturn.score;

/** Where a primary statutory return variance is in its life cycle. */
public enum PrimaryStatutoryReturnVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryStatutoryReturnVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
