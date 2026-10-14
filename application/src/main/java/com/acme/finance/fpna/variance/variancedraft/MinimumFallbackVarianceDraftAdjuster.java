package com.acme.finance.fpna.variance.variancedraft;

public record MinimumFallbackVarianceDraftAdjuster(double minimum) implements FallbackVarianceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackVarianceDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
