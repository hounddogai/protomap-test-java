package com.acme.finance.taxops.filing.filingadjustment;

public final class GlobalFilingAdjustments {
    private GlobalFilingAdjustments() {}

    /** Starts a global filing adjustment in status idle. */
    public static GlobalFilingAdjustment newGlobalFilingAdjustment(String code, String title) {
        return new GlobalFilingAdjustment(code, title, 0.0, 0, 0.0, GlobalFilingAdjustmentStatus.IDLE);
    }
}
