package com.acme.finance.taxops.withholding.withholdingreview;

public record PercentWeightedWithholdingRequestAdjuster(double percent) implements WeightedWithholdingRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedWithholdingRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
