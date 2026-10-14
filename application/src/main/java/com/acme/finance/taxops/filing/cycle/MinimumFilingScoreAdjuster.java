package com.acme.finance.taxops.filing.cycle;

public record MinimumFilingScoreAdjuster(double minimum) implements FilingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
