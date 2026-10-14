package com.acme.finance.credit.limitbreach.agreement;

public final class StrictLimitBreachAgreements {
    private StrictLimitBreachAgreements() {}

    /** Starts a strict limit breach agreement in status requested. */
    public static StrictLimitBreachAgreement newStrictLimitBreachAgreement(String code, String title) {
        return new StrictLimitBreachAgreement(
                code,
                title,
                0,
                0,
                "",
                0,
                "",
                "",
                "",
                StrictLimitBreachAgreementStatus.REQUESTED);
    }
}
