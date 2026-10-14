package com.acme.finance.taxops.nexus.digest;

public final class NexusDigests {
    private NexusDigests() {}

    /** Starts a nexus digest in status proposed. */
    public static NexusDigest newNexusDigest(String code, String label) {
        return new NexusDigest(code, label, 0.0, 0, 0, 0, NexusDigestStatus.PROPOSED);
    }
}
