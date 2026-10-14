package com.acme.finance.taxops.provision.window;

import java.util.Map;

public record UnitLenientProvisionWindowAdjuster(
        Map<String, Double> factors) implements LenientProvisionWindowAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LenientProvisionWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
