package com.acme.finance.regreport.statutoryreturn.cycle;

/** Where a manual statutory return estimate is in its life cycle. */
public enum ManualStatutoryReturnEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualStatutoryReturnEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
