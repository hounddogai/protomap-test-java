package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingStandalonePriceQuotaAdjuster(double step) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
