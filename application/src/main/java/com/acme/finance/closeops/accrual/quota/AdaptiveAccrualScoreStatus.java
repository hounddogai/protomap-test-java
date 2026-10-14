package com.acme.finance.closeops.accrual.quota;

/** Where a adaptive accrual score is in its life cycle. */
public enum AdaptiveAccrualScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveAccrualScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
