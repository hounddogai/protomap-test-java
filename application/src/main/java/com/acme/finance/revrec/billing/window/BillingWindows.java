package com.acme.finance.revrec.billing.window;

public final class BillingWindows {
    private BillingWindows() {}

    /** Starts a billing window in status draft. */
    public static BillingWindow newBillingWindow(String code, String title) {
        return new BillingWindow(code, title, "", "", 0.0, BillingWindowStatus.DRAFT);
    }
}
