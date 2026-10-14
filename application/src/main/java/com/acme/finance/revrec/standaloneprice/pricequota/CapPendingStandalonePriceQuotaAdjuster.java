package com.acme.finance.revrec.standaloneprice.pricequota;

public record CapPendingStandalonePriceQuotaAdjuster(double cap) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        return Math.min(value, cap);
    }
}
