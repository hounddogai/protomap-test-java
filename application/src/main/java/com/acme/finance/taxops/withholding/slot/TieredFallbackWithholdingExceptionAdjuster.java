package com.acme.finance.taxops.withholding.slot;

import java.util.List;

public record TieredFallbackWithholdingExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackWithholdingExceptionStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackWithholdingException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
