package com.acme.finance.taxops.taxlot.checkpoint;

public final class TaxLotMappings {
    private TaxLotMappings() {}

    /** Starts a tax lot mapping in status open. */
    public static TaxLotMapping newTaxLotMapping(String code, String label) {
        return new TaxLotMapping(code, label, "", 0, 0, "", "", 0, false, 0.0, "", TaxLotMappingStatus.OPEN);
    }
}
