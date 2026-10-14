package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceDigestAdjuster(double step) implements StandalonePriceDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
