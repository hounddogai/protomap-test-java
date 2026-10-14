package com.acme.finance.investor.nav.draft;

public final class GlobalNavThresholds {
    private GlobalNavThresholds() {}

    /** Starts a global nav threshold in status requested. */
    public static GlobalNavThreshold newGlobalNavThreshold(String code, String title) {
        return new GlobalNavThreshold(code, title, false, "", 0, false, GlobalNavThresholdStatus.REQUESTED);
    }
}
