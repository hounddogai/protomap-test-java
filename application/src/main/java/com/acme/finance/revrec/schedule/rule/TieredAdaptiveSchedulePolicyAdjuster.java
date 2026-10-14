package com.acme.finance.revrec.schedule.rule;

import java.util.List;

public record TieredAdaptiveSchedulePolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveSchedulePolicyModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveSchedulePolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
