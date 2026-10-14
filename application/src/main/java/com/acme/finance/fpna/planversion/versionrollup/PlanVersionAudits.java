package com.acme.finance.fpna.planversion.versionrollup;

public final class PlanVersionAudits {
    private PlanVersionAudits() {}

    /** Starts a plan version audit in status created. */
    public static PlanVersionAudit newPlanVersionAudit(String code, String title) {
        return new PlanVersionAudit(code, title, "", 0.0, 0.0, 0.0, "", 0.0, 0.0, "", PlanVersionAuditStatus.CREATED);
    }
}
