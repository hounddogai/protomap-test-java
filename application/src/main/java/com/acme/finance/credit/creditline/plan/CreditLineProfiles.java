package com.acme.finance.credit.creditline.plan;

public final class CreditLineProfiles {
    private CreditLineProfiles() {}

    /** Starts a credit line profile in status created. */
    public static CreditLineProfile newCreditLineProfile(String code, String label) {
        return new CreditLineProfile(code, label, 0, 0, 0, 0, 0, 0, 0, 0.0, CreditLineProfileStatus.CREATED);
    }
}
