package com.acme.finance.revrec.standaloneprice.pricemanifest;

public final class AdaptiveStandalonePriceQuotas {
    private AdaptiveStandalonePriceQuotas() {}

    /** Starts a adaptive standalone price quota in status proposed. */
    public static AdaptiveStandalonePriceQuota newAdaptiveStandalonePriceQuota(String code, String name) {
        return new AdaptiveStandalonePriceQuota(
                code,
                name,
                "",
                0.0,
                "",
                false,
                0,
                0.0,
                false,
                AdaptiveStandalonePriceQuotaStatus.PROPOSED);
    }
}
