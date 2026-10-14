package com.acme.finance.closeops.consolidation.target;

public final class ConsolidationManifests {
    private ConsolidationManifests() {}

    /** Starts a consolidation manifest in status proposed. */
    public static ConsolidationManifest newConsolidationManifest(String code, String title) {
        return new ConsolidationManifest(code, title, 0, 0, 0.0, "", 0.0, ConsolidationManifestStatus.PROPOSED);
    }
}
