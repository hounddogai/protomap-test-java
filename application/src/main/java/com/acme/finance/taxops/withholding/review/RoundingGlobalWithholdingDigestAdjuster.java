package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalWithholdingDigestAdjuster(double step) implements GlobalWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalWithholdingDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
