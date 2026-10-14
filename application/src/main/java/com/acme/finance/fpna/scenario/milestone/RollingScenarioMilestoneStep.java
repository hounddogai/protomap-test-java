package com.acme.finance.fpna.scenario.milestone;

/** One step of the rolling scenario milestone calculation. */
public interface RollingScenarioMilestoneStep {
    String describe();

    double adjust(RollingScenarioMilestone item, double value);
}
