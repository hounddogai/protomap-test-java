package com.acme.finance.closeops.elimination.estimate;

public final class EliminationManifests {
    private EliminationManifests() {}

    /** Starts a elimination manifest in status requested. */
    public static EliminationManifest newEliminationManifest(String code, String label) {
        return new EliminationManifest(code, label, 0, 0, 0.0, 0, 0.0, EliminationManifestStatus.REQUESTED);
    }
}
