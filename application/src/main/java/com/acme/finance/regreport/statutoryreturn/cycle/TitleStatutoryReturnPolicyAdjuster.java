package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.Map;

public record TitleStatutoryReturnPolicyAdjuster(Map<String, Double> factors) implements StatutoryReturnPolicyFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StatutoryReturnPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
