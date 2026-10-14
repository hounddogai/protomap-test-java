package com.acme.finance.fpna.variance.group;

public record PercentVarianceTemplateAdjuster(double percent) implements VarianceTemplateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
