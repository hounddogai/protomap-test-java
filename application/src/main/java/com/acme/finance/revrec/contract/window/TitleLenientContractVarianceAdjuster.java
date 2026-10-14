package com.acme.finance.revrec.contract.window;

import java.util.Map;

public record TitleLenientContractVarianceAdjuster(
        Map<String, Double> factors) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
