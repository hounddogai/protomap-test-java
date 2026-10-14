package com.acme.finance.fpna.driver.driverrule;

import java.util.List;

public record TieredDriverDigestAdjuster(List<Double> bounds, List<Double> rates) implements DriverDigestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
