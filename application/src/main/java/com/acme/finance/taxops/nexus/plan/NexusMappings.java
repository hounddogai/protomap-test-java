package com.acme.finance.taxops.nexus.plan;

import java.util.HashMap;

public final class NexusMappings {
    private NexusMappings() {}

    /** Starts a nexus mapping in status planned. */
    public static NexusMapping newNexusMapping(String code, String label) {
        return new NexusMapping(code, label, 0, 0.0, false, new HashMap<>(), 0, NexusMappingStatus.PLANNED);
    }
}
