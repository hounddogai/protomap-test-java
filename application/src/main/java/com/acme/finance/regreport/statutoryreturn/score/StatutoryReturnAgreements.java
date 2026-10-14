package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;

public final class StatutoryReturnAgreements {
    private StatutoryReturnAgreements() {}

    /** Starts a statutory return agreement in status draft. */
    public static StatutoryReturnAgreement newStatutoryReturnAgreement(String code, String title) {
        return new StatutoryReturnAgreement(
                code,
                title,
                "",
                new ArrayList<>(),
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                StatutoryReturnAgreementStatus.DRAFT);
    }
}
