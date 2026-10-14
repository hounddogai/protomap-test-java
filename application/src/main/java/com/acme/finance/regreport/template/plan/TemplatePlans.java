package com.acme.finance.regreport.template.plan;

public final class TemplatePlans {
    private TemplatePlans() {}

    /** Starts a template plan in status proposed. */
    public static TemplatePlan newTemplatePlan(String code, String title) {
        return new TemplatePlan(code, title, 0, "", "", "", "", TemplatePlanStatus.PROPOSED);
    }
}
