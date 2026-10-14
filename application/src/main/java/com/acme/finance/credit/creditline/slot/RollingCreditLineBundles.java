package com.acme.finance.credit.creditline.slot;

public final class RollingCreditLineBundles {
    private RollingCreditLineBundles() {}

    /** Starts a rolling credit line bundle in status draft. */
    public static RollingCreditLineBundle newRollingCreditLineBundle(String code, String label) {
        return new RollingCreditLineBundle(code, label, "", "", 0.0, RollingCreditLineBundleStatus.DRAFT);
    }
}
