package com.acme.finance.taxops.withholding.withholdingreview;

public record MinimumWeightedWithholdingRequestAdjuster(double minimum) implements WeightedWithholdingRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedWithholdingRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
