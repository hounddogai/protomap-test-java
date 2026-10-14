package com.acme.finance.taxops.taxlot.tier;

public final class TaxLotTiers {
    private TaxLotTiers() {}

    /** Starts a tax lot tier in status requested. */
    public static TaxLotTier newTaxLotTier(String code, String title) {
        return new TaxLotTier(code, title, 0.0, "", "", TaxLotTierStatus.REQUESTED);
    }
}
