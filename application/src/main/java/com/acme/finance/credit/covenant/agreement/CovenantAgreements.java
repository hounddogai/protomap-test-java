package com.acme.finance.credit.covenant.agreement;

public final class CovenantAgreements {
    private CovenantAgreements() {}

    /** Starts a covenant agreement in status created. */
    public static CovenantAgreement newCovenantAgreement(String code, String label) {
        return new CovenantAgreement(code, label, 0, 0.0, "", 0, 0, 0.0, 0, CovenantAgreementStatus.CREATED);
    }
}
