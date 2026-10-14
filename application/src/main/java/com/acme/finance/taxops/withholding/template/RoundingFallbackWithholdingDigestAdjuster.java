package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackWithholdingDigestAdjuster(double step) implements FallbackWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackWithholdingDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
