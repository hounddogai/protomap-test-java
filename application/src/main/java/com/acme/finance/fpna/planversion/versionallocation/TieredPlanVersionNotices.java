package com.acme.finance.fpna.planversion.versionallocation;

import java.util.HashMap;

public final class TieredPlanVersionNotices {
    private TieredPlanVersionNotices() {}

    /** Starts a tiered plan version notice in status new. */
    public static TieredPlanVersionNotice newTieredPlanVersionNotice(String code, String title) {
        return new TieredPlanVersionNotice(
                code,
                title,
                0,
                new HashMap<>(),
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                "",
                TieredPlanVersionNoticeStatus.NEW);
    }
}
