package com.acme.finance.fpna.driver.driverrule;

public record MinimumDriverDigestAdjuster(double minimum) implements DriverDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
