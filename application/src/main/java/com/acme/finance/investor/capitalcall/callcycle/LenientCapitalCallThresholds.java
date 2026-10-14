package com.acme.finance.investor.capitalcall.callcycle;

public final class LenientCapitalCallThresholds {
    private LenientCapitalCallThresholds() {}

    /** Starts a lenient capital call threshold in status draft. */
    public static LenientCapitalCallThreshold newLenientCapitalCallThreshold(String code, String title) {
        return new LenientCapitalCallThreshold(code, title, "", 0, 0.0, LenientCapitalCallThresholdStatus.DRAFT);
    }
}
