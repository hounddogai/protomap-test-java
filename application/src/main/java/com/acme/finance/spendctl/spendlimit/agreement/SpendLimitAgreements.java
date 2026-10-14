package com.acme.finance.spendctl.spendlimit.agreement;

public final class SpendLimitAgreements {
    private SpendLimitAgreements() {}

    /** Starts a spend limit agreement in status draft. */
    public static SpendLimitAgreement newSpendLimitAgreement(String code, String label) {
        return new SpendLimitAgreement(code, label, 0.0, "", false, SpendLimitAgreementStatus.DRAFT);
    }
}
