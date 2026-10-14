package com.acme.finance.taxops.filing.allocation;

/** One step of the scheduled filing rule calculation. */
public interface ScheduledFilingRuleStep {
    String describe();

    double adjust(ScheduledFilingRule item, double value);
}
