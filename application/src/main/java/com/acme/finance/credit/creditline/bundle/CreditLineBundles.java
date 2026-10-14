package com.acme.finance.credit.creditline.bundle;

public final class CreditLineBundles {
    private CreditLineBundles() {}

    /** Starts a credit line bundle in status new. */
    public static CreditLineBundle newCreditLineBundle(String code, String title) {
        return new CreditLineBundle(code, title, 0.0, 0, 0, "", "", "", CreditLineBundleStatus.NEW);
    }
}
