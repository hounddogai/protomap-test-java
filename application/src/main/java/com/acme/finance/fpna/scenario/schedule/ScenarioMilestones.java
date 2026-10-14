package com.acme.finance.fpna.scenario.schedule;

public final class ScenarioMilestones {
    private ScenarioMilestones() {}

    /** Starts a scenario milestone in status new. */
    public static ScenarioMilestone newScenarioMilestone(String code, String label) {
        return new ScenarioMilestone(code, label, 0.0, 0.0, 0.0, ScenarioMilestoneStatus.NEW);
    }
}
