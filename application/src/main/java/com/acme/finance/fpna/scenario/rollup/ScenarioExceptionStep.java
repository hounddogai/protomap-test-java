package com.acme.finance.fpna.scenario.rollup;

/** One step of the scenario exception calculation. */
public interface ScenarioExceptionStep {
    String describe();

    double adjust(ScenarioException item, double value);
}
