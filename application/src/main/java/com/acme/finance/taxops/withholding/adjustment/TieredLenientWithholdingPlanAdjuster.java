package com.acme.finance.taxops.withholding.adjustment;

import java.util.List;

public record TieredLenientWithholdingPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientWithholdingPlanFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientWithholdingPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
