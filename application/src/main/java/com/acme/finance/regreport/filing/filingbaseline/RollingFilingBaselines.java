package com.acme.finance.regreport.filing.filingbaseline;

public final class RollingFilingBaselines {
    private RollingFilingBaselines() {}

    /** Starts a rolling filing baseline in status draft. */
    public static RollingFilingBaseline newRollingFilingBaseline(String code, String label) {
        return new RollingFilingBaseline(
                code,
                label,
                0.0,
                "",
                "",
                "",
                0,
                0,
                "",
                "",
                false,
                RollingFilingBaselineStatus.DRAFT);
    }
}
