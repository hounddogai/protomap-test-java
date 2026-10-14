package com.acme.finance.revrec.contract.cycle;

import java.util.Map;

public record LabelContractCycleAdjuster(Map<String, Double> factors) implements ContractCycleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ContractCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
