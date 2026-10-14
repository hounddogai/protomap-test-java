package com.acme.finance.closeops.accrual.digest;

public final class AccrualAgreements {
    private AccrualAgreements() {}

    /** Starts a accrual agreement in status created. */
    public static AccrualAgreement newAccrualAgreement(String code, String name) {
        return new AccrualAgreement(code, name, 0.0, 0.0, 0, "", AccrualAgreementStatus.CREATED);
    }
}
