package com.acme.finance.investor.fund.agreement;

/** One step of the fund agreement calculation. */
public interface FundAgreementModifier {
    String describe();

    double adjust(FundAgreement item, double value);
}
