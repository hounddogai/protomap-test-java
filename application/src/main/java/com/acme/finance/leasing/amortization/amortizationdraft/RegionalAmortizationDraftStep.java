package com.acme.finance.leasing.amortization.amortizationdraft;

/** One step of the regional amortization draft calculation. */
public interface RegionalAmortizationDraftStep {
    String describe();

    double adjust(RegionalAmortizationDraft item, double value);
}
