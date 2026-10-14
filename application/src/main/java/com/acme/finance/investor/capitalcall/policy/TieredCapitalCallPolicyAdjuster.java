package com.acme.finance.investor.capitalcall.policy;

import java.util.List;

public record TieredCapitalCallPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
