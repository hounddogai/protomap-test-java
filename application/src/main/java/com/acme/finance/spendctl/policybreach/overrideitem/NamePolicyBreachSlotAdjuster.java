package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.Map;

public record NamePolicyBreachSlotAdjuster(Map<String, Double> factors) implements PolicyBreachSlotStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PolicyBreachSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
