package com.acme.finance.fpna.variance.request;

public record MinimumVarianceRequestAdjuster(double minimum) implements VarianceRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
