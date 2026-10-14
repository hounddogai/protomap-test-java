package com.acme.finance.taxops.nexus.baseline;

public final class NexusSegments {
    private NexusSegments() {}

    /** Starts a nexus segment in status created. */
    public static NexusSegment newNexusSegment(String code, String name) {
        return new NexusSegment(code, name, 0, 0.0, 0, 0, "", NexusSegmentStatus.CREATED);
    }
}
