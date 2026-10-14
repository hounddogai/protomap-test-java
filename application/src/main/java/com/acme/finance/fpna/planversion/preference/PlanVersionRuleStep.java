package com.acme.finance.fpna.planversion.preference;

/** One step of the plan version rule calculation. */
public interface PlanVersionRuleStep {
    String describe();

    double adjust(PlanVersionRule item, double value);
}
