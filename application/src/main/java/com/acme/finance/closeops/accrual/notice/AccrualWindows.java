package com.acme.finance.closeops.accrual.notice;

import java.util.HashMap;

public final class AccrualWindows {
    private AccrualWindows() {}

    /** Starts a accrual window in status new. */
    public static AccrualWindow newAccrualWindow(String code, String title) {
        return new AccrualWindow(code, title, 0.0, new HashMap<>(), 0, "", 0, "", 0, AccrualWindowStatus.NEW);
    }
}
