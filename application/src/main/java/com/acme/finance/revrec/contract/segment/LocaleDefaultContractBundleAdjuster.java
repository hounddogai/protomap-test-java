package com.acme.finance.revrec.contract.segment;

import java.util.Map;

public record LocaleDefaultContractBundleAdjuster(
        Map<String, Double> factors) implements DefaultContractBundleAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(DefaultContractBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
