package com.acme.finance.fpna.scenario.template;

/** One step of the scenario template calculation. */
public interface ScenarioTemplateAdjuster {
    String describe();

    double adjust(ScenarioTemplate item, double value);
}
