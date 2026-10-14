package com.acme.finance.fpna.scenario.milestone;

/** One step of the scenario budget calculation. */
public interface ScenarioBudgetFactor {
    String describe();

    double adjust(ScenarioBudget item, double value);
}
