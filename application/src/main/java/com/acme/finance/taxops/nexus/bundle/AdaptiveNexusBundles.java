package com.acme.finance.taxops.nexus.bundle;

public final class AdaptiveNexusBundles {
    private AdaptiveNexusBundles() {}

    /** Starts a adaptive nexus bundle in status created. */
    public static AdaptiveNexusBundle newAdaptiveNexusBundle(String code, String label) {
        return new AdaptiveNexusBundle(code, label, 0, "", 0.0, "", 0, "", 0, "", AdaptiveNexusBundleStatus.CREATED);
    }
}
