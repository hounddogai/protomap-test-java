package com.acme.finance.revrec.contract.allocation;

import java.util.Map;

public record SourceFallbackContractRecordAdjuster(Map<String, Double> factors) implements FallbackContractRecordStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FallbackContractRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
