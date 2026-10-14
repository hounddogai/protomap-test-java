package com.acme.finance.cashmgmt.cashposition.rule;

public final class CashPositionAgreements {
    private CashPositionAgreements() {}

    /** Starts a cash position agreement in status proposed. */
    public static CashPositionAgreement newCashPositionAgreement(String code, String title) {
        return new CashPositionAgreement(
                code,
                title,
                0,
                0.0,
                0.0,
                "",
                0,
                0.0,
                0,
                0.0,
                0,
                CashPositionAgreementStatus.PROPOSED);
    }
}
