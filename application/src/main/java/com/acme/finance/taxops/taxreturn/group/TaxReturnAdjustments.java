package com.acme.finance.taxops.taxreturn.group;

public final class TaxReturnAdjustments {
    private TaxReturnAdjustments() {}

    /** Starts a tax return adjustment in status open. */
    public static TaxReturnAdjustment newTaxReturnAdjustment(String code, String name) {
        return new TaxReturnAdjustment(code, name, "", 0, "", TaxReturnAdjustmentStatus.OPEN);
    }
}
