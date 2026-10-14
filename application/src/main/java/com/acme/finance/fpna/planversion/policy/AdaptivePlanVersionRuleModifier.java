package com.acme.finance.fpna.planversion.policy;

/** One step of the adaptive plan version rule calculation. */
public interface AdaptivePlanVersionRuleModifier {
    String describe();

    double adjust(AdaptivePlanVersionRule item, double value);
}
