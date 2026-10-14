package com.acme.finance.fpna.driver.request;

public record MinimumDriverRequestAdjuster(double minimum) implements DriverRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
