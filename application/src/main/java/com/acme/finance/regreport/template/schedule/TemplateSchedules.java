package com.acme.finance.regreport.template.schedule;

public final class TemplateSchedules {
    private TemplateSchedules() {}

    /** Starts a template schedule in status planned. */
    public static TemplateSchedule newTemplateSchedule(String code, String title) {
        return new TemplateSchedule(code, title, "", 0.0, 0, "", "", TemplateScheduleStatus.PLANNED);
    }
}
