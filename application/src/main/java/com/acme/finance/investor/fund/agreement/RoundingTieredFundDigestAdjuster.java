package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredFundDigestAdjuster(double step) implements TieredFundDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredFundDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
