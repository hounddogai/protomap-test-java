package com.acme.finance.revrec.deferral.window;

public final class DeferralWindows {
    private DeferralWindows() {}

    /** Starts a deferral window in status open. */
    public static DeferralWindow newDeferralWindow(String code, String title) {
        return new DeferralWindow(code, title, "", 0, "", false, "", 0.0, "", DeferralWindowStatus.OPEN);
    }
}
