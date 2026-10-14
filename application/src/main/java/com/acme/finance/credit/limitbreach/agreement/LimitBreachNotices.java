package com.acme.finance.credit.limitbreach.agreement;

public final class LimitBreachNotices {
    private LimitBreachNotices() {}

    /** Starts a limit breach notice in status idle. */
    public static LimitBreachNotice newLimitBreachNotice(String code, String label) {
        return new LimitBreachNotice(code, label, "", "", 0.0, 0, 0, "", 0, 0.0, LimitBreachNoticeStatus.IDLE);
    }
}
