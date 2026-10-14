package com.acme.finance.revrec.standaloneprice.pricequota;

public record MinimumPendingStandalonePriceQuotaAdjuster(
        double minimum) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
