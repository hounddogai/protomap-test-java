package com.acme.finance.fpna.headcountplan.claim;

public final class RollingHeadcountPlanTemplates {
    private RollingHeadcountPlanTemplates() {}

    /** Starts a rolling headcount plan template in status proposed. */
    public static RollingHeadcountPlanTemplate newRollingHeadcountPlanTemplate(String code, String title) {
        return new RollingHeadcountPlanTemplate(
                code,
                title,
                0,
                0,
                0,
                false,
                0.0,
                0.0,
                "",
                "",
                RollingHeadcountPlanTemplateStatus.PROPOSED);
    }
}
