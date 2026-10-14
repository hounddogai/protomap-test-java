package com.acme.finance.fpna.planversion.adjustment;

public final class PlanVersionAgreements {
    private PlanVersionAgreements() {}

    /** Starts a plan version agreement in status created. */
    public static PlanVersionAgreement newPlanVersionAgreement(String code, String title) {
        return new PlanVersionAgreement(code, title, "", 0, 0.0, 0.0, "", "", PlanVersionAgreementStatus.CREATED);
    }
}
