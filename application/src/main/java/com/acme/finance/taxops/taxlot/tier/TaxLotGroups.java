package com.acme.finance.taxops.taxlot.tier;

public final class TaxLotGroups {
    private TaxLotGroups() {}

    /** Starts a tax lot group in status requested. */
    public static TaxLotGroup newTaxLotGroup(String code, String title) {
        return new TaxLotGroup(code, title, "", 0, 0, TaxLotGroupStatus.REQUESTED);
    }
}
