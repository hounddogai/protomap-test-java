package com.acme.finance.fpna.headcountplan.template;

public final class HeadcountPlanAgreements {
    private HeadcountPlanAgreements() {}

    /** Starts a headcount plan agreement in status planned. */
    public static HeadcountPlanAgreement newHeadcountPlanAgreement(String code, String name) {
        return new HeadcountPlanAgreement(
                code,
                name,
                0.0,
                "",
                false,
                0,
                0.0,
                "",
                0.0,
                HeadcountPlanAgreementStatus.PLANNED);
    }
}
