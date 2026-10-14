package com.acme.finance.fpna.scenario.variance;

/** One step of the scenario variance calculation. */
public interface ScenarioVarianceModifier {
    String describe();

    double adjust(ScenarioVariance item, double value);
}
