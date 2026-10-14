package com.acme.finance.taxops.taxlot.rollup;

public final class TaxLotRollups {
    private TaxLotRollups() {}

    /** Starts a tax lot rollup in status requested. */
    public static TaxLotRollup newTaxLotRollup(String code, String label) {
        return new TaxLotRollup(code, label, "", "", 0.0, TaxLotRollupStatus.REQUESTED);
    }
}
