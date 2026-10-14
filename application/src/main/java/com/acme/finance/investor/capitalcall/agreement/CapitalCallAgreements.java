package com.acme.finance.investor.capitalcall.agreement;

public final class CapitalCallAgreements {
    private CapitalCallAgreements() {}

    /** Starts a capital call agreement in status idle. */
    public static CapitalCallAgreement newCapitalCallAgreement(String code, String name) {
        return new CapitalCallAgreement(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0,
                false,
                "",
                0,
                0,
                CapitalCallAgreementStatus.IDLE);
    }
}
