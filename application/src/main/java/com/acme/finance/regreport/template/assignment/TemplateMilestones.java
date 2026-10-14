package com.acme.finance.regreport.template.assignment;

import java.util.HashMap;

public final class TemplateMilestones {
    private TemplateMilestones() {}

    /** Starts a template milestone in status planned. */
    public static TemplateMilestone newTemplateMilestone(String code, String title) {
        return new TemplateMilestone(
                code,
                title,
                0,
                0.0,
                new HashMap<>(),
                "",
                0,
                0.0,
                0,
                "",
                0,
                TemplateMilestoneStatus.PLANNED);
    }
}
