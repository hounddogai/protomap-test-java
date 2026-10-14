package com.acme.finance.closeops.periodclose.agreement;

public final class PeriodCloseAgreements {
    private PeriodCloseAgreements() {}

    /** Starts a period close agreement in status proposed. */
    public static PeriodCloseAgreement newPeriodCloseAgreement(String code, String name) {
        return new PeriodCloseAgreement(code, name, 0.0, 0, 0, 0.0, false, PeriodCloseAgreementStatus.PROPOSED);
    }
}
