package com.acme.finance.taxops.nexus.schedule;

public final class NexusBatches {
    private NexusBatches() {}

    /** Starts a nexus batch in status planned. */
    public static NexusBatch newNexusBatch(String code, String name) {
        return new NexusBatch(code, name, 0.0, "", 0, 0.0, NexusBatchStatus.PLANNED);
    }
}
