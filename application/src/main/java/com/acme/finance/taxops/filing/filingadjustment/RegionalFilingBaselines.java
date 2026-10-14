package com.acme.finance.taxops.filing.filingadjustment;

public final class RegionalFilingBaselines {
    private RegionalFilingBaselines() {}

    /** Starts a regional filing baseline in status created. */
    public static RegionalFilingBaseline newRegionalFilingBaseline(String code, String name) {
        return new RegionalFilingBaseline(
                code,
                name,
                0,
                0.0,
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                0.0,
                RegionalFilingBaselineStatus.CREATED);
    }
}
