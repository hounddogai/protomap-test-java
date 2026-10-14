package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalStandalonePriceVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
