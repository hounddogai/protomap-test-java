package com.acme.finance.regreport.filing.window;

public record MinimumManualFilingWindowAdjuster(double minimum) implements ManualFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualFilingWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
