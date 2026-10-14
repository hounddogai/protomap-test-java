package com.acme.finance.fpna.scenario.claim;

public final class CappedScenarioMilestones {
    private CappedScenarioMilestones() {}

    /** Starts a capped scenario milestone in status open. */
    public static CappedScenarioMilestone newCappedScenarioMilestone(String code, String title) {
        return new CappedScenarioMilestone(code, title, 0.0, 0, "", CappedScenarioMilestoneStatus.OPEN);
    }
}
