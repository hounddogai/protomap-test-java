package com.acme.finance.credit.creditline.plan;

public final class CreditLineOverrides {
    private CreditLineOverrides() {}

    /** Starts a credit line override in status created. */
    public static CreditLineOverride newCreditLineOverride(String code, String label) {
        return new CreditLineOverride(code, label, "", 0.0, "", CreditLineOverrideStatus.CREATED);
    }
}
