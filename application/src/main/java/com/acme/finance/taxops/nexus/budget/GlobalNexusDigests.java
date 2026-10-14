package com.acme.finance.taxops.nexus.budget;

public final class GlobalNexusDigests {
    private GlobalNexusDigests() {}

    /** Starts a global nexus digest in status proposed. */
    public static GlobalNexusDigest newGlobalNexusDigest(String code, String title) {
        return new GlobalNexusDigest(code, title, 0, 0.0, "", GlobalNexusDigestStatus.PROPOSED);
    }
}
