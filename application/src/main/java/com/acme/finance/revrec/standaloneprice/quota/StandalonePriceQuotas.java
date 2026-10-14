package com.acme.finance.revrec.standaloneprice.quota;

public final class StandalonePriceQuotas {
    private StandalonePriceQuotas() {}

    /** Starts a standalone price quota in status proposed. */
    public static StandalonePriceQuota newStandalonePriceQuota(String code, String label) {
        return new StandalonePriceQuota(code, label, "", 0, 0.0, StandalonePriceQuotaStatus.PROPOSED);
    }
}
