package com.acme.finance.closeops.consolidation.plan;

/** One step of the consolidation plan calculation. */
public interface ConsolidationPlanStep {
    String describe();

    double adjust(ConsolidationPlan item, double value);
}
