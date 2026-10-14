package com.acme.finance.revrec.contract.baseline;

import java.util.Map;

public record RegionFallbackContractExceptionAdjuster(
        Map<String, Double> factors) implements FallbackContractExceptionModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FallbackContractException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
