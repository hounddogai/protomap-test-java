package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

public record TieredPolicyBreachDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PolicyBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
