package com.acme.finance.taxops.filing.recorditem;

/** One step of the tiered filing agreement calculation. */
public interface TieredFilingAgreementAdjuster {
    String describe();

    double adjust(TieredFilingAgreement item, double value);
}
