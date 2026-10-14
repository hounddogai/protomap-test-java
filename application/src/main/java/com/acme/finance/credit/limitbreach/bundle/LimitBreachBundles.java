package com.acme.finance.credit.limitbreach.bundle;

public final class LimitBreachBundles {
    private LimitBreachBundles() {}

    /** Starts a limit breach bundle in status new. */
    public static LimitBreachBundle newLimitBreachBundle(String code, String label) {
        return new LimitBreachBundle(code, label, "", 0.0, "", 0.0, "", 0, LimitBreachBundleStatus.NEW);
    }
}
