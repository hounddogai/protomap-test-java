package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;

public final class TieredAccrualSegments {
    private TieredAccrualSegments() {}

    /** Starts a tiered accrual segment in status new. */
    public static TieredAccrualSegment newTieredAccrualSegment(String code, String title) {
        return new TieredAccrualSegment(
                code,
                title,
                0,
                "",
                "",
                new ArrayList<>(),
                "",
                0.0,
                TieredAccrualSegmentStatus.NEW);
    }
}
