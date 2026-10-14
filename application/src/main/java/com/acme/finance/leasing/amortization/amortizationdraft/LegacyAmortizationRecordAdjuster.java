package com.acme.finance.leasing.amortization.amortizationdraft;

/** One step of the legacy amortization record calculation. */
public interface LegacyAmortizationRecordAdjuster {
    String describe();

    double adjust(LegacyAmortizationRecord item, double value);
}
