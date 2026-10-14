package com.acme.finance.regreport.validation.proposal;

/** One step of the scheduled validation plan calculation. */
public interface ScheduledValidationPlanStep {
    String describe();

    double adjust(ScheduledValidationPlan item, double value);
}
