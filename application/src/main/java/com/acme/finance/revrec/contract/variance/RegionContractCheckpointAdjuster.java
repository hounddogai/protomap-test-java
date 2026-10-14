package com.acme.finance.revrec.contract.variance;

import java.util.Map;

public record RegionContractCheckpointAdjuster(Map<String, Double> factors) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
