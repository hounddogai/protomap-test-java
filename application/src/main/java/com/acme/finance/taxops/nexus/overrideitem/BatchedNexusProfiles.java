package com.acme.finance.taxops.nexus.overrideitem;

public final class BatchedNexusProfiles {
    private BatchedNexusProfiles() {}

    /** Starts a batched nexus profile in status draft. */
    public static BatchedNexusProfile newBatchedNexusProfile(String code, String title) {
        return new BatchedNexusProfile(code, title, 0.0, 0, 0.0, 0, "", false, 0.0, BatchedNexusProfileStatus.DRAFT);
    }
}
