package com.acme.finance.regreport.template.profile;

public final class LenientTemplateSchedules {
    private LenientTemplateSchedules() {}

    /** Starts a lenient template schedule in status proposed. */
    public static LenientTemplateSchedule newLenientTemplateSchedule(String code, String title) {
        return new LenientTemplateSchedule(code, title, false, 0, "", LenientTemplateScheduleStatus.PROPOSED);
    }
}
