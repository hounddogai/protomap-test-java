package com.acme.finance.credit.creditline.budget;

public final class CreditLineAgreements {
    private CreditLineAgreements() {}

    /** Starts a credit line agreement in status open. */
    public static CreditLineAgreement newCreditLineAgreement(String code, String title) {
        return new CreditLineAgreement(code, title, 0, 0.0, "", 0.0, 0.0, 0.0, "", 0.0, CreditLineAgreementStatus.OPEN);
    }
}
