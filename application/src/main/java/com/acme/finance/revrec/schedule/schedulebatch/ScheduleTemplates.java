package com.acme.finance.revrec.schedule.schedulebatch;

public final class ScheduleTemplates {
    private ScheduleTemplates() {}

    /** Starts a schedule template in status created. */
    public static ScheduleTemplate newScheduleTemplate(String code, String title) {
        return new ScheduleTemplate(code, title, 0, "", 0.0, 0, 0, 0, ScheduleTemplateStatus.CREATED);
    }
}
