package com.acme.finance.revrec.contract.contractagreement;

import java.util.Map;

public record ChannelContractMetricAdjuster(Map<String, Double> factors) implements ContractMetricModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
