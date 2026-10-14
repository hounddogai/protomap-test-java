package com.acme.finance.taxops.taxreturn.adjustment;

public final class RegionalTaxReturnAdjustments {
    private RegionalTaxReturnAdjustments() {}

    /** Starts a regional tax return adjustment in status created. */
    public static RegionalTaxReturnAdjustment newRegionalTaxReturnAdjustment(String code, String title) {
        return new RegionalTaxReturnAdjustment(
                code,
                title,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                RegionalTaxReturnAdjustmentStatus.CREATED);
    }
}
