package com.acme.finance.fpna.scenario.audit;

/** One step of the scenario adjustment calculation. */
public interface ScenarioAdjustmentStep {
    String describe();

    double adjust(ScenarioAdjustment item, double value);
}
