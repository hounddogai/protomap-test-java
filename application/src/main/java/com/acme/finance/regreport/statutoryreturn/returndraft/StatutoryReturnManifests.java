package com.acme.finance.regreport.statutoryreturn.returndraft;

public final class StatutoryReturnManifests {
    private StatutoryReturnManifests() {}

    /** Starts a statutory return manifest in status proposed. */
    public static StatutoryReturnManifest newStatutoryReturnManifest(String code, String label) {
        return new StatutoryReturnManifest(code, label, "", false, 0.0, StatutoryReturnManifestStatus.PROPOSED);
    }
}
