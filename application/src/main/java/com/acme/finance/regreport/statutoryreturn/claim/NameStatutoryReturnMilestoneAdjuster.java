package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.Map;

public record NameStatutoryReturnMilestoneAdjuster(
        Map<String, Double> factors) implements StatutoryReturnMilestoneModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StatutoryReturnMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
