package com.acme.finance.taxops.nexus.entry;

public final class NexusRequests {
    private NexusRequests() {}

    /** Starts a nexus request in status new. */
    public static NexusRequest newNexusRequest(String code, String title) {
        return new NexusRequest(code, title, "", "", 0, 0.0, "", NexusRequestStatus.NEW);
    }
}
