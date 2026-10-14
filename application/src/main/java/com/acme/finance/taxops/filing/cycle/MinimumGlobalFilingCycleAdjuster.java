package com.acme.finance.taxops.filing.cycle;

public record MinimumGlobalFilingCycleAdjuster(double minimum) implements GlobalFilingCycleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalFilingCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
