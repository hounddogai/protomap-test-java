package com.acme.finance.regreport.template.profile;

import java.util.List;

public record TieredLenientTemplateMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientTemplateMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientTemplateMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
