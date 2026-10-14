package com.acme.finance.regreport.filing.filingcheckpoint;

public final class FilingBaselines {
    private FilingBaselines() {}

    /** Starts a filing baseline in status proposed. */
    public static FilingBaseline newFilingBaseline(String code, String label) {
        return new FilingBaseline(code, label, "", 0, 0.0, 0.0, 0, "", FilingBaselineStatus.PROPOSED);
    }
}
