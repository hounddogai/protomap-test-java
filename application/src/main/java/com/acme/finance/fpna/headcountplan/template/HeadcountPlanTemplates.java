package com.acme.finance.fpna.headcountplan.template;

public final class HeadcountPlanTemplates {
    private HeadcountPlanTemplates() {}

    /** Starts a headcount plan template in status draft. */
    public static HeadcountPlanTemplate newHeadcountPlanTemplate(String code, String name) {
        return new HeadcountPlanTemplate(code, name, 0, "", 0.0, HeadcountPlanTemplateStatus.DRAFT);
    }
}
