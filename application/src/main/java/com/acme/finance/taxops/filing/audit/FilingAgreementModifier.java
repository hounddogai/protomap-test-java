package com.acme.finance.taxops.filing.audit;

/** One step of the filing agreement calculation. */
public interface FilingAgreementModifier {
    String describe();

    double adjust(FilingAgreement item, double value);
}
