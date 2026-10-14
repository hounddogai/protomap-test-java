package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveStandalonePriceBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveStandalonePriceBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
