package com.acme.finance.revrec.contract.agreement;

import java.util.Map;

public record LabelContractGroupAdjuster(Map<String, Double> factors) implements ContractGroupStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ContractGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
