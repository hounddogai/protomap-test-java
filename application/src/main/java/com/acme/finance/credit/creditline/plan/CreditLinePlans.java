package com.acme.finance.credit.creditline.plan;

public final class CreditLinePlans {
    private CreditLinePlans() {}

    /** Starts a credit line plan in status draft. */
    public static CreditLinePlan newCreditLinePlan(String code, String title) {
        return new CreditLinePlan(code, title, "", "", false, 0.0, CreditLinePlanStatus.DRAFT);
    }
}
