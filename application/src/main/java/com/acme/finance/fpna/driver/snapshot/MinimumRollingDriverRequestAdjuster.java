package com.acme.finance.fpna.driver.snapshot;

public record MinimumRollingDriverRequestAdjuster(double minimum) implements RollingDriverRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingDriverRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
