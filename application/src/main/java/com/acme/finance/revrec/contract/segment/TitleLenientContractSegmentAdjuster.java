package com.acme.finance.revrec.contract.segment;

import java.util.Map;

public record TitleLenientContractSegmentAdjuster(
        Map<String, Double> factors) implements LenientContractSegmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LenientContractSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
