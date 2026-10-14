package com.acme.finance.fpna.scenario.milestone;

public final class RollingScenarioMilestones {
    private RollingScenarioMilestones() {}

    /** Starts a rolling scenario milestone in status requested. */
    public static RollingScenarioMilestone newRollingScenarioMilestone(String code, String label) {
        return new RollingScenarioMilestone(
                code,
                label,
                "",
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                "",
                "",
                RollingScenarioMilestoneStatus.REQUESTED);
    }
}
