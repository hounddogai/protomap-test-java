package com.acme.finance.closeops.accrual.notice;

public final class AccrualNotices {
    private AccrualNotices() {}

    /** Starts a accrual notice in status created. */
    public static AccrualNotice newAccrualNotice(String code, String label) {
        return new AccrualNotice(code, label, "", 0.0, 0, "", 0, AccrualNoticeStatus.CREATED);
    }
}
