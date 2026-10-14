package com.acme.finance.closeops.accrual.milestone;

public final class LegacyAccrualNotices {
    private LegacyAccrualNotices() {}

    /** Starts a legacy accrual notice in status draft. */
    public static LegacyAccrualNotice newLegacyAccrualNotice(String code, String name) {
        return new LegacyAccrualNotice(code, name, 0, "", 0.0, 0.0, 0.0, false, LegacyAccrualNoticeStatus.DRAFT);
    }
}
