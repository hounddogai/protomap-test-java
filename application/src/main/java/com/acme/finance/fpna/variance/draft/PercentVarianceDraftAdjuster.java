package com.acme.finance.fpna.variance.draft;

public record PercentVarianceDraftAdjuster(double percent) implements VarianceDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
