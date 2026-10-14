package com.acme.finance.credit.covenant.rollup;

/** One step of the covenant plan calculation. */
public interface CovenantPlanAdjuster {
    String describe();

    double adjust(CovenantPlan item, double value);
}
