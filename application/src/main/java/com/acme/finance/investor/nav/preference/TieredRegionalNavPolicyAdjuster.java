package com.acme.finance.investor.nav.preference;

import java.util.List;

public record TieredRegionalNavPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalNavPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalNavPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
