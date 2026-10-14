package com.acme.finance.fpna.variance.cycle;

public record PercentVarianceAdjustmentAdjuster(double percent) implements VarianceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
