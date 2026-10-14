package com.acme.finance.revrec.schedule.schedulenotice;

public final class DefaultScheduleMilestones {
    private DefaultScheduleMilestones() {}

    /** Starts a default schedule milestone in status new. */
    public static DefaultScheduleMilestone newDefaultScheduleMilestone(String code, String label) {
        return new DefaultScheduleMilestone(
                code,
                label,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                "",
                DefaultScheduleMilestoneStatus.NEW);
    }
}
