package com.acme.finance.credit.creditline.quota;

public final class CreditLineTargets {
    private CreditLineTargets() {}

    /** Starts a credit line target in status new. */
    public static CreditLineTarget newCreditLineTarget(String code, String title) {
        return new CreditLineTarget(code, title, "", "", "", 0.0, 0.0, false, CreditLineTargetStatus.NEW);
    }
}
