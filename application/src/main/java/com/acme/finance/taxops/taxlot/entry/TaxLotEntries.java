package com.acme.finance.taxops.taxlot.entry;

public final class TaxLotEntries {
    private TaxLotEntries() {}

    /** Starts a tax lot entry in status created. */
    public static TaxLotEntry newTaxLotEntry(String code, String name) {
        return new TaxLotEntry(code, name, 0, "", "", TaxLotEntryStatus.CREATED);
    }
}
