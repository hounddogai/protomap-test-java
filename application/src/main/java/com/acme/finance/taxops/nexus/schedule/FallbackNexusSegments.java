package com.acme.finance.taxops.nexus.schedule;

public final class FallbackNexusSegments {
    private FallbackNexusSegments() {}

    /** Starts a fallback nexus segment in status open. */
    public static FallbackNexusSegment newFallbackNexusSegment(String code, String name) {
        return new FallbackNexusSegment(code, name, 0.0, 0.0, false, 0, "", 0, "", FallbackNexusSegmentStatus.OPEN);
    }
}
