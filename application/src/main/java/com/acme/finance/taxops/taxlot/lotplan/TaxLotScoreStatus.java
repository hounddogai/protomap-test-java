package com.acme.finance.taxops.taxlot.lotplan;

/** Where a tax lot score is in its life cycle. */
public enum TaxLotScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxLotScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
