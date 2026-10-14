package com.acme.finance.investor.capitalcall.claim;

public final class ManualCapitalCallAgreements {
    private ManualCapitalCallAgreements() {}

    /** Starts a manual capital call agreement in status idle. */
    public static ManualCapitalCallAgreement newManualCapitalCallAgreement(String code, String label) {
        return new ManualCapitalCallAgreement(code, label, "", 0, 0.0, ManualCapitalCallAgreementStatus.IDLE);
    }
}
