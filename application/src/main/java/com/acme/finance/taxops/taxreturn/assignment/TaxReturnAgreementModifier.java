package com.acme.finance.taxops.taxreturn.assignment;

/** One step of the tax return agreement calculation. */
public interface TaxReturnAgreementModifier {
    String describe();

    double adjust(TaxReturnAgreement item, double value);
}
