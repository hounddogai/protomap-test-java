package com.acme.finance.regreport.statutoryreturn.metric;

/** Where a statutory return variance is in its life cycle. */
public enum StatutoryReturnVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StatutoryReturnVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
