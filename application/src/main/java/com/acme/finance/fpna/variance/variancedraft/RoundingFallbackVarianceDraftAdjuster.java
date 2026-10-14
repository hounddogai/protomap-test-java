package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackVarianceDraftAdjuster(double step) implements FallbackVarianceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackVarianceDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
