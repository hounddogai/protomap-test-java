package com.acme.finance.revrec.contract.window;

import java.util.List;

public record TieredLenientContractVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
