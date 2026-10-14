package com.acme.finance.investor.capitalcall.manifest;

public final class CapitalCallManifests {
    private CapitalCallManifests() {}

    /** Starts a capital call manifest in status open. */
    public static CapitalCallManifest newCapitalCallManifest(String code, String name) {
        return new CapitalCallManifest(code, name, "", 0.0, 0.0, CapitalCallManifestStatus.OPEN);
    }
}
