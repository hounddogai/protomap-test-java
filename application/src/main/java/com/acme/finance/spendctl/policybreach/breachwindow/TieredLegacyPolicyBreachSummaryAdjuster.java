package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;

public record TieredLegacyPolicyBreachSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyPolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyPolicyBreachSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
