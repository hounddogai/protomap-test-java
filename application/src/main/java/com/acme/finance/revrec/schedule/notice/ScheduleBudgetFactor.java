package com.acme.finance.revrec.schedule.notice;

/** One step of the schedule budget calculation. */
public interface ScheduleBudgetFactor {
    String describe();

    double adjust(ScheduleBudget item, double value);
}
