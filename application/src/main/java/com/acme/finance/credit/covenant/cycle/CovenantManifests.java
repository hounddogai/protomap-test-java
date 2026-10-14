package com.acme.finance.credit.covenant.cycle;

public final class CovenantManifests {
    private CovenantManifests() {}

    /** Starts a covenant manifest in status new. */
    public static CovenantManifest newCovenantManifest(String code, String name) {
        return new CovenantManifest(code, name, 0.0, 0, 0.0, 0.0, CovenantManifestStatus.NEW);
    }
}
