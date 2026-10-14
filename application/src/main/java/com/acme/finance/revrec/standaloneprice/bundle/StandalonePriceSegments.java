package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;

public final class StandalonePriceSegments {
    private StandalonePriceSegments() {}

    /** Starts a standalone price segment in status open. */
    public static StandalonePriceSegment newStandalonePriceSegment(String code, String name) {
        return new StandalonePriceSegment(
                code,
                name,
                "",
                0.0,
                0,
                0.0,
                false,
                new ArrayList<>(),
                0.0,
                "",
                0.0,
                StandalonePriceSegmentStatus.OPEN);
    }
}
