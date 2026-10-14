package com.acme.finance.fpna.scenario.proposal;

/** One step of the scenario baseline calculation. */
public interface ScenarioBaselineModifier {
    String describe();

    double adjust(ScenarioBaseline item, double value);
}
