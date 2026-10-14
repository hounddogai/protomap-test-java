package com.acme.finance.taxops.provision.digest;

import java.util.Map;

public record CountryProvisionBudgetAdjuster(Map<String, Double> factors) implements ProvisionBudgetFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ProvisionBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
