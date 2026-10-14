package com.acme.finance.revrec.schedule.rule;

/** One step of the manual schedule rule calculation. */
public interface ManualScheduleRuleStep {
    String describe();

    double adjust(ManualScheduleRule item, double value);
}
