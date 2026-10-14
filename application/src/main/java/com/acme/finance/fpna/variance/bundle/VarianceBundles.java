package com.acme.finance.fpna.variance.bundle;

public final class VarianceBundles {
    private VarianceBundles() {}

    /** Starts a variance bundle in status requested. */
    public static VarianceBundle newVarianceBundle(String code, String name) {
        return new VarianceBundle(code, name, "", 0, "", VarianceBundleStatus.REQUESTED);
    }
}
