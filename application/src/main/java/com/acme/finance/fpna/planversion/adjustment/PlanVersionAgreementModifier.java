package com.acme.finance.fpna.planversion.adjustment;

/** One step of the plan version agreement calculation. */
public interface PlanVersionAgreementModifier {
    String describe();

    double adjust(PlanVersionAgreement item, double value);
}
