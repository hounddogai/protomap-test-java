package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.HashMap;

public final class ManualLimitBreachAgreements {
    private ManualLimitBreachAgreements() {}

    /** Starts a manual limit breach agreement in status created. */
    public static ManualLimitBreachAgreement newManualLimitBreachAgreement(String code, String label) {
        return new ManualLimitBreachAgreement(
                code,
                label,
                "",
                0,
                new HashMap<>(),
                "",
                "",
                0,
                ManualLimitBreachAgreementStatus.CREATED);
    }
}
