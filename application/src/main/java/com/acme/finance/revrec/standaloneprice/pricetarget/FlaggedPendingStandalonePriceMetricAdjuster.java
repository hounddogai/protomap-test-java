package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingStandalonePriceMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
