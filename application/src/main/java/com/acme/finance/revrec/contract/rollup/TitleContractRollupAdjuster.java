package com.acme.finance.revrec.contract.rollup;

import java.util.Map;

public record TitleContractRollupAdjuster(Map<String, Double> factors) implements ContractRollupAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ContractRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
