package com.acme.finance.taxops.filing.adjustment;

public final class FilingAdjustments {
    private FilingAdjustments() {}

    /** Starts a filing adjustment in status idle. */
    public static FilingAdjustment newFilingAdjustment(String code, String name) {
        return new FilingAdjustment(code, name, "", 0.0, 0.0, 0, 0, FilingAdjustmentStatus.IDLE);
    }
}
