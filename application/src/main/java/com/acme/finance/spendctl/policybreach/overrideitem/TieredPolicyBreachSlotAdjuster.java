package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

public record TieredPolicyBreachSlotAdjuster(List<Double> bounds, List<Double> rates) implements PolicyBreachSlotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
