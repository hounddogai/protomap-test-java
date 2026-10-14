package com.acme.finance.fpna.driver.agreement;

public record MinimumDriverClaimAdjuster(double minimum) implements DriverClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
