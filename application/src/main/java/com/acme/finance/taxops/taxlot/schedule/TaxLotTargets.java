package com.acme.finance.taxops.taxlot.schedule;

public final class TaxLotTargets {
    private TaxLotTargets() {}

    /** Starts a tax lot target in status new. */
    public static TaxLotTarget newTaxLotTarget(String code, String name) {
        return new TaxLotTarget(code, name, 0.0, "", 0, "", 0.0, 0, 0, 0.0, 0, TaxLotTargetStatus.NEW);
    }
}
