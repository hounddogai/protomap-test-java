package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;

public final class CreditLineWindows {
    private CreditLineWindows() {}

    /** Starts a credit line window in status open. */
    public static CreditLineWindow newCreditLineWindow(String code, String name) {
        return new CreditLineWindow(code, name, "", "", new ArrayList<>(), 0.0, 0.0, CreditLineWindowStatus.OPEN);
    }
}
