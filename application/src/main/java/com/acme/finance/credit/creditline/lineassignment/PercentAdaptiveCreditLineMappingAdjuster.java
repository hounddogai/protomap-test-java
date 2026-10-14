package com.acme.finance.credit.creditline.lineassignment;

public record PercentAdaptiveCreditLineMappingAdjuster(double percent) implements AdaptiveCreditLineMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveCreditLineMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
