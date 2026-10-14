package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;

public final class WeightedRenewalAgreements {
    private WeightedRenewalAgreements() {}

    /** Starts a weighted renewal agreement in status proposed. */
    public static WeightedRenewalAgreement newWeightedRenewalAgreement(String code, String title) {
        return new WeightedRenewalAgreement(
                code,
                title,
                0,
                false,
                new ArrayList<>(),
                0,
                WeightedRenewalAgreementStatus.PROPOSED);
    }
}
