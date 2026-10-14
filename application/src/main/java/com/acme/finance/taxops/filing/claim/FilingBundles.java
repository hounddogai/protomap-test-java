package com.acme.finance.taxops.filing.claim;

public final class FilingBundles {
    private FilingBundles() {}

    /** Starts a filing bundle in status requested. */
    public static FilingBundle newFilingBundle(String code, String label) {
        return new FilingBundle(code, label, 0.0, 0.0, false, "", "", "", 0, 0, FilingBundleStatus.REQUESTED);
    }
}
