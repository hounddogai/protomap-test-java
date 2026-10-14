package com.acme.finance.fpna.scenario.estimate;

/** One step of the scenario segment calculation. */
public interface ScenarioSegmentModifier {
    String describe();

    double adjust(ScenarioSegment item, double value);
}
