package com.acme.finance.revrec.contract.baseline;

import java.util.Map;

public record TitlePrimaryContractCycleAdjuster(Map<String, Double> factors) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
