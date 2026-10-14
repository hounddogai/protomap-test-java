package com.acme.finance.regreport.template.profile;

public final class LenientTemplateMilestones {
    private LenientTemplateMilestones() {}

    /** Starts a lenient template milestone in status draft. */
    public static LenientTemplateMilestone newLenientTemplateMilestone(String code, String title) {
        return new LenientTemplateMilestone(code, title, false, 0, 0, 0, 0.0, LenientTemplateMilestoneStatus.DRAFT);
    }
}
