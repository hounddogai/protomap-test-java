package com.acme.finance.taxops.taxlot.batch;

/** Where a tax lot batch is in its life cycle. */
public enum TaxLotBatchStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxLotBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
