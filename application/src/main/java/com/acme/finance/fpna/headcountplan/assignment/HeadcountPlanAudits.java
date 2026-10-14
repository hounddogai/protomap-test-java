package com.acme.finance.fpna.headcountplan.assignment;

public final class HeadcountPlanAudits {
    private HeadcountPlanAudits() {}

    /** Starts a headcount plan audit in status draft. */
    public static HeadcountPlanAudit newHeadcountPlanAudit(String code, String label) {
        return new HeadcountPlanAudit(code, label, "", 0, "", false, 0.0, 0, HeadcountPlanAuditStatus.DRAFT);
    }
}
