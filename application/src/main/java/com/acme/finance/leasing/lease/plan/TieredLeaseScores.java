package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;

public final class TieredLeaseScores {
    private TieredLeaseScores() {}

    /** Starts a tiered lease score in status planned. */
    public static TieredLeaseScore newTieredLeaseScore(String code, String title) {
        return new TieredLeaseScore(
                code,
                title,
                "",
                0.0,
                "",
                false,
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                TieredLeaseScoreStatus.PLANNED);
    }
}
