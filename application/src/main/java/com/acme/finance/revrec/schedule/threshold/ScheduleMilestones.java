package com.acme.finance.revrec.schedule.threshold;

public final class ScheduleMilestones {
    private ScheduleMilestones() {}

    /** Starts a schedule milestone in status open. */
    public static ScheduleMilestone newScheduleMilestone(String code, String label) {
        return new ScheduleMilestone(code, label, 0.0, "", "", 0.0, 0, "", ScheduleMilestoneStatus.OPEN);
    }
}
