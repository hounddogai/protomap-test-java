package com.acme.finance.closeops.accrual.estimate;

public final class AccrualBundles {
    private AccrualBundles() {}

    /** Starts a accrual bundle in status new. */
    public static AccrualBundle newAccrualBundle(String code, String title) {
        return new AccrualBundle(code, title, "", "", "", 0, 0, 0, 0, AccrualBundleStatus.NEW);
    }
}
