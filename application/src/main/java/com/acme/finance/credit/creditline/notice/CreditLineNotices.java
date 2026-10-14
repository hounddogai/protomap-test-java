package com.acme.finance.credit.creditline.notice;

public final class CreditLineNotices {
    private CreditLineNotices() {}

    /** Starts a credit line notice in status draft. */
    public static CreditLineNotice newCreditLineNotice(String code, String title) {
        return new CreditLineNotice(code, title, "", 0.0, "", false, 0, 0, "", CreditLineNoticeStatus.DRAFT);
    }
}
