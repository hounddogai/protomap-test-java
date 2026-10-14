package com.acme.finance.taxops.taxreturn.profile;

/** One step of the default tax return agreement calculation. */
public interface DefaultTaxReturnAgreementFactor {
    String describe();

    double adjust(DefaultTaxReturnAgreement item, double value);
}
