package com.acme.finance.regreport.filing.baseline;

public final class CappedFilingBaselines {
    private CappedFilingBaselines() {}

    /** Starts a capped filing baseline in status planned. */
    public static CappedFilingBaseline newCappedFilingBaseline(String code, String name) {
        return new CappedFilingBaseline(code, name, false, "", 0.0, 0, 0, CappedFilingBaselineStatus.PLANNED);
    }
}
