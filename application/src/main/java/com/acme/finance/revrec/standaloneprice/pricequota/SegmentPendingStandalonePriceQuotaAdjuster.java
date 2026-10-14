package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.Map;

public record SegmentPendingStandalonePriceQuotaAdjuster(
        Map<String, Double> factors) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
