package com.acme.finance.fpna.headcountplan.template;

/** One step of the headcount plan agreement calculation. */
public interface HeadcountPlanAgreementStep {
    String describe();

    double adjust(HeadcountPlanAgreement item, double value);
}
