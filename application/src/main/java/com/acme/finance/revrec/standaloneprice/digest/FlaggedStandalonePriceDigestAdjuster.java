package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStandalonePriceDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements StandalonePriceDigestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StandalonePriceDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
