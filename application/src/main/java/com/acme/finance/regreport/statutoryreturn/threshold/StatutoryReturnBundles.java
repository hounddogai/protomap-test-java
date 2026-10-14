package com.acme.finance.regreport.statutoryreturn.threshold;

public final class StatutoryReturnBundles {
    private StatutoryReturnBundles() {}

    /** Starts a statutory return bundle in status planned. */
    public static StatutoryReturnBundle newStatutoryReturnBundle(String code, String title) {
        return new StatutoryReturnBundle(code, title, 0, 0, 0, 0, StatutoryReturnBundleStatus.PLANNED);
    }
}
