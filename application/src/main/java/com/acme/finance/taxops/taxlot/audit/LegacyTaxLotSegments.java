package com.acme.finance.taxops.taxlot.audit;

import java.util.HashMap;

public final class LegacyTaxLotSegments {
    private LegacyTaxLotSegments() {}

    /** Starts a legacy tax lot segment in status created. */
    public static LegacyTaxLotSegment newLegacyTaxLotSegment(String code, String title) {
        return new LegacyTaxLotSegment(
                code,
                title,
                0.0,
                false,
                new HashMap<>(),
                0.0,
                "",
                LegacyTaxLotSegmentStatus.CREATED);
    }
}
