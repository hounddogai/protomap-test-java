package com.acme.finance.fpna.scenario.schedule;

/** One step of the scenario milestone calculation. */
public interface ScenarioMilestoneStep {
    String describe();

    double adjust(ScenarioMilestone item, double value);
}
