package com.acme.finance.cashmgmt.pool.segment;

import java.util.HashMap;

public final class PoolSegments {
    private PoolSegments() {}

    /** Starts a pool segment in status planned. */
    public static PoolSegment newPoolSegment(String code, String name) {
        return new PoolSegment(
                code,
                name,
                false,
                "",
                false,
                "",
                "",
                0,
                0.0,
                new HashMap<>(),
                PoolSegmentStatus.PLANNED);
    }
}
