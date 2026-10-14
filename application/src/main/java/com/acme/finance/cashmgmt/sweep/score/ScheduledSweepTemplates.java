package com.acme.finance.cashmgmt.sweep.score;

public final class ScheduledSweepTemplates {
    private ScheduledSweepTemplates() {}

    /** Starts a scheduled sweep template in status created. */
    public static ScheduledSweepTemplate newScheduledSweepTemplate(String code, String label) {
        return new ScheduledSweepTemplate(code, label, 0, "", "", "", "", 0.0, ScheduledSweepTemplateStatus.CREATED);
    }
}
