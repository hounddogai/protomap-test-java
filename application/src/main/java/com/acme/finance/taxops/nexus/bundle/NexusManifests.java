package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;

public final class NexusManifests {
    private NexusManifests() {}

    /** Starts a nexus manifest in status open. */
    public static NexusManifest newNexusManifest(String code, String name) {
        return new NexusManifest(code, name, false, 0, 0, 0, new ArrayList<>(), 0, NexusManifestStatus.OPEN);
    }
}
