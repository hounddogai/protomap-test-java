package com.acme.finance.leasing.amortization.cycle;

/** One step of the strict amortization record calculation. */
public interface StrictAmortizationRecordFactor {
    String describe();

    double adjust(StrictAmortizationRecord item, double value);
}
