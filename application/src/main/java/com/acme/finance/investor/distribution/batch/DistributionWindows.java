package com.acme.finance.investor.distribution.batch;

public final class DistributionWindows {
    private DistributionWindows() {}

    /** Starts a distribution window in status draft. */
    public static DistributionWindow newDistributionWindow(String code, String title) {
        return new DistributionWindow(code, title, "", 0.0, 0.0, 0, 0.0, "", DistributionWindowStatus.DRAFT);
    }
}
