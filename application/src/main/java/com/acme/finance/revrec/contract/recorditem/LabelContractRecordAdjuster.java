package com.acme.finance.revrec.contract.recorditem;

import java.util.Map;

public record LabelContractRecordAdjuster(Map<String, Double> factors) implements ContractRecordFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ContractRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
