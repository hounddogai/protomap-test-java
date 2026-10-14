package com.acme.finance.taxops.nexus.recorditem;

public final class DefaultNexusBatches {
    private DefaultNexusBatches() {}

    /** Starts a default nexus batch in status created. */
    public static DefaultNexusBatch newDefaultNexusBatch(String code, String label) {
        return new DefaultNexusBatch(code, label, 0.0, 0.0, 0.0, "", 0, "", 0, DefaultNexusBatchStatus.CREATED);
    }
}
