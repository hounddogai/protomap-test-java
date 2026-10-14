package com.acme.finance.regreport.template.summary;

import java.util.List;

public record TieredPrimaryTemplateScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
