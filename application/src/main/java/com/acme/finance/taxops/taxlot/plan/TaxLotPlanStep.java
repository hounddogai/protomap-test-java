package com.acme.finance.taxops.taxlot.plan;

/** One step of the tax lot plan calculation. */
public interface TaxLotPlanStep {
    String describe();

    double adjust(TaxLotPlan item, double value);
}
