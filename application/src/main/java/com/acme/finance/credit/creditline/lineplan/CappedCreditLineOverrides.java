package com.acme.finance.credit.creditline.lineplan;

public final class CappedCreditLineOverrides {
    private CappedCreditLineOverrides() {}

    /** Starts a capped credit line override in status proposed. */
    public static CappedCreditLineOverride newCappedCreditLineOverride(String code, String label) {
        return new CappedCreditLineOverride(code, label, "", 0, "", "", false, CappedCreditLineOverrideStatus.PROPOSED);
    }
}
