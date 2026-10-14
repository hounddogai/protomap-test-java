package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;

public final class RenewalAgreements {
    private RenewalAgreements() {}

    /** Starts a renewal agreement in status new. */
    public static RenewalAgreement newRenewalAgreement(String code, String name) {
        return new RenewalAgreement(
                code,
                name,
                "",
                "",
                0.0,
                new ArrayList<>(),
                0,
                "",
                0.0,
                0.0,
                "",
                RenewalAgreementStatus.NEW);
    }
}
