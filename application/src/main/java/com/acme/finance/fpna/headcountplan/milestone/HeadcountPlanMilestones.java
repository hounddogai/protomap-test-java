package com.acme.finance.fpna.headcountplan.milestone;

public final class HeadcountPlanMilestones {
    private HeadcountPlanMilestones() {}

    /** Starts a headcount plan milestone in status open. */
    public static HeadcountPlanMilestone newHeadcountPlanMilestone(String code, String title) {
        return new HeadcountPlanMilestone(code, title, 0, 0.0, 0.0, "", 0, HeadcountPlanMilestoneStatus.OPEN);
    }
}
