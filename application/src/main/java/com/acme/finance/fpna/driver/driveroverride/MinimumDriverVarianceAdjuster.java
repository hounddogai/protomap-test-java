package com.acme.finance.fpna.driver.driveroverride;

public record MinimumDriverVarianceAdjuster(double minimum) implements DriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
