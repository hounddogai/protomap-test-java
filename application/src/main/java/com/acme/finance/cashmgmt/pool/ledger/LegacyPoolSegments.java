package com.acme.finance.cashmgmt.pool.ledger;

public final class LegacyPoolSegments {
    private LegacyPoolSegments() {}

    /** Starts a legacy pool segment in status proposed. */
    public static LegacyPoolSegment newLegacyPoolSegment(String code, String name) {
        return new LegacyPoolSegment(code, name, 0.0, 0.0, 0.0, "", LegacyPoolSegmentStatus.PROPOSED);
    }
}
