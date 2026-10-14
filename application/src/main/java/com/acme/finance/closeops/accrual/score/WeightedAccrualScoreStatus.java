package com.acme.finance.closeops.accrual.score;

/** Where a weighted accrual score is in its life cycle. */
public enum WeightedAccrualScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedAccrualScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
