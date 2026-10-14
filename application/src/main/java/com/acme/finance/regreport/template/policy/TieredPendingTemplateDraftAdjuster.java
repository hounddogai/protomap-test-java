package com.acme.finance.regreport.template.policy;

import java.util.List;

public record TieredPendingTemplateDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingTemplateDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingTemplateDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
