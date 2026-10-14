package com.acme.finance.taxops.taxreturn.plan;

/** One step of the tax return plan calculation. */
public interface TaxReturnPlanFactor {
    String describe();

    double adjust(TaxReturnPlan item, double value);
}
