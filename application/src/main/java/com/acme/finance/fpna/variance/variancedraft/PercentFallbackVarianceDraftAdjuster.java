package com.acme.finance.fpna.variance.variancedraft;

public record PercentFallbackVarianceDraftAdjuster(double percent) implements FallbackVarianceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackVarianceDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
