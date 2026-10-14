package com.acme.finance.fpna.planversion.adjustment;

public final class LegacyPlanVersionNotices {
    private LegacyPlanVersionNotices() {}

    /** Starts a legacy plan version notice in status planned. */
    public static LegacyPlanVersionNotice newLegacyPlanVersionNotice(String code, String title) {
        return new LegacyPlanVersionNotice(code, title, "", 0.0, 0, "", 0, 0, LegacyPlanVersionNoticeStatus.PLANNED);
    }
}
