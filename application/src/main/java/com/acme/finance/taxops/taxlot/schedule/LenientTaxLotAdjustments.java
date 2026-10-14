package com.acme.finance.taxops.taxlot.schedule;

public final class LenientTaxLotAdjustments {
    private LenientTaxLotAdjustments() {}

    /** Starts a lenient tax lot adjustment in status proposed. */
    public static LenientTaxLotAdjustment newLenientTaxLotAdjustment(String code, String label) {
        return new LenientTaxLotAdjustment(code, label, false, "", 0.0, 0.0, LenientTaxLotAdjustmentStatus.PROPOSED);
    }
}
