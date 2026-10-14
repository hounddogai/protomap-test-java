package com.acme.finance.taxops.filing.threshold;

public final class FilingBaselines {
    private FilingBaselines() {}

    /** Starts a filing baseline in status proposed. */
    public static FilingBaseline newFilingBaseline(String code, String title) {
        return new FilingBaseline(code, title, 0.0, "", 0, 0, "", 0.0, FilingBaselineStatus.PROPOSED);
    }
}
