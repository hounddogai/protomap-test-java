package com.acme.finance.fpna.planversion.request;

public final class PlanVersionTemplates {
    private PlanVersionTemplates() {}

    /** Starts a plan version template in status open. */
    public static PlanVersionTemplate newPlanVersionTemplate(String code, String title) {
        return new PlanVersionTemplate(code, title, "", 0.0, 0.0, 0, PlanVersionTemplateStatus.OPEN);
    }
}
