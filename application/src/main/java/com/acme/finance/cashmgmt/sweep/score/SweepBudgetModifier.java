package com.acme.finance.cashmgmt.sweep.score;

/** One step of the sweep budget calculation. */
public interface SweepBudgetModifier {
    String describe();

    double adjust(SweepBudget item, double value);
}
