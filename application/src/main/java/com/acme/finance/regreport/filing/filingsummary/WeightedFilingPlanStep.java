package com.acme.finance.regreport.filing.filingsummary;

/** One step of the weighted filing plan calculation. */
public interface WeightedFilingPlanStep {
    String describe();

    double adjust(WeightedFilingPlan item, double value);
}
