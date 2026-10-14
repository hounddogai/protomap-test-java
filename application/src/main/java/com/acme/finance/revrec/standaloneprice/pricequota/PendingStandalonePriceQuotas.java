package com.acme.finance.revrec.standaloneprice.pricequota;

public final class PendingStandalonePriceQuotas {
    private PendingStandalonePriceQuotas() {}

    /** Starts a pending standalone price quota in status requested. */
    public static PendingStandalonePriceQuota newPendingStandalonePriceQuota(String code, String label) {
        return new PendingStandalonePriceQuota(
                code,
                label,
                "",
                false,
                0.0,
                PendingStandalonePriceQuotaStatus.REQUESTED);
    }
}
