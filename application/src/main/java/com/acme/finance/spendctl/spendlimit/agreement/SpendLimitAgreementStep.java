package com.acme.finance.spendctl.spendlimit.agreement;

/** One step of the spend limit agreement calculation. */
public interface SpendLimitAgreementStep {
    String describe();

    double adjust(SpendLimitAgreement item, double value);
}
