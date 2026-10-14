package com.acme.finance.taxops.withholding.baseline;

public record PercentWithholdingMappingAdjuster(double percent) implements WithholdingMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
