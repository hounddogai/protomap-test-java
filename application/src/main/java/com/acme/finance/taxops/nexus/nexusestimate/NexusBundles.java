package com.acme.finance.taxops.nexus.nexusestimate;

public final class NexusBundles {
    private NexusBundles() {}

    /** Starts a nexus bundle in status new. */
    public static NexusBundle newNexusBundle(String code, String title) {
        return new NexusBundle(code, title, 0.0, "", 0, "", NexusBundleStatus.NEW);
    }
}
