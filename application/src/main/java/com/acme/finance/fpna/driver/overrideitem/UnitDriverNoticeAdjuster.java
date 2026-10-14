package com.acme.finance.fpna.driver.overrideitem;

import java.util.Map;

public record UnitDriverNoticeAdjuster(Map<String, Double> factors) implements DriverNoticeModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DriverNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
