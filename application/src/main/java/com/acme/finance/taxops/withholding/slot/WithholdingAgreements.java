package com.acme.finance.taxops.withholding.slot;

public final class WithholdingAgreements {
    private WithholdingAgreements() {}

    /** Starts a withholding agreement in status requested. */
    public static WithholdingAgreement newWithholdingAgreement(String code, String name) {
        return new WithholdingAgreement(code, name, 0.0, "", 0, "", "", WithholdingAgreementStatus.REQUESTED);
    }
}
