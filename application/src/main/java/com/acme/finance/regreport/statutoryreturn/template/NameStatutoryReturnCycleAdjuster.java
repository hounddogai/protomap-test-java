package com.acme.finance.regreport.statutoryreturn.template;

import java.util.Map;

public record NameStatutoryReturnCycleAdjuster(Map<String, Double> factors) implements StatutoryReturnCycleAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StatutoryReturnCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
