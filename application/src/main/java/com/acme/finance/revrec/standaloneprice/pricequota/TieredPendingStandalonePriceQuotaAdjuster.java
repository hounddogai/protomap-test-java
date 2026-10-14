package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.List;

public record TieredPendingStandalonePriceQuotaAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
