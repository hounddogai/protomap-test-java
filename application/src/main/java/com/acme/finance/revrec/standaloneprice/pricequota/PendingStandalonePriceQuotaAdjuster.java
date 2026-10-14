package com.acme.finance.revrec.standaloneprice.pricequota;

/** One step of the pending standalone price quota calculation. */
public interface PendingStandalonePriceQuotaAdjuster {
    String describe();

    double adjust(PendingStandalonePriceQuota item, double value);
}
