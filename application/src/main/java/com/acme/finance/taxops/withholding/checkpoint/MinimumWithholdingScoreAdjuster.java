package com.acme.finance.taxops.withholding.checkpoint;

public record MinimumWithholdingScoreAdjuster(double minimum) implements WithholdingScoreStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
