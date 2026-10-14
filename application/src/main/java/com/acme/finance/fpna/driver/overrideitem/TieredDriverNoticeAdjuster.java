package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;

public record TieredDriverNoticeAdjuster(List<Double> bounds, List<Double> rates) implements DriverNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
