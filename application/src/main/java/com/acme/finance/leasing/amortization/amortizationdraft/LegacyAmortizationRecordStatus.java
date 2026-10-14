package com.acme.finance.leasing.amortization.amortizationdraft;

/** Where a legacy amortization record is in its life cycle. */
public enum LegacyAmortizationRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyAmortizationRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
