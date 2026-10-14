package com.acme.finance.credit.covenant.agreement;

/** One step of the covenant agreement calculation. */
public interface CovenantAgreementStep {
    String describe();

    double adjust(CovenantAgreement item, double value);
}
