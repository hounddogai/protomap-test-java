package com.acme.finance.regreport.statutoryreturn.metric;

/** One step of the statutory return plan calculation. */
public interface StatutoryReturnPlanModifier {
    String describe();

    double adjust(StatutoryReturnPlan item, double value);
}
