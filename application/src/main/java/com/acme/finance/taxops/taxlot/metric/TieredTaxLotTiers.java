package com.acme.finance.taxops.taxlot.metric;

public final class TieredTaxLotTiers {
    private TieredTaxLotTiers() {}

    /** Starts a tiered tax lot tier in status proposed. */
    public static TieredTaxLotTier newTieredTaxLotTier(String code, String title) {
        return new TieredTaxLotTier(code, title, "", 0.0, "", TieredTaxLotTierStatus.PROPOSED);
    }
}
