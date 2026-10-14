package com.acme.finance.leasing.amortization.cycle;

/** Where a strict amortization record is in its life cycle. */
public enum StrictAmortizationRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictAmortizationRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
