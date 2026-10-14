package com.acme.finance.investor.capitalcall.window;

public final class CapitalCallThresholds {
    private CapitalCallThresholds() {}

    /** Starts a capital call threshold in status proposed. */
    public static CapitalCallThreshold newCapitalCallThreshold(String code, String label) {
        return new CapitalCallThreshold(code, label, "", 0, 0, "", CapitalCallThresholdStatus.PROPOSED);
    }
}
