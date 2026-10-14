package com.acme.finance.regreport.template.notice;

import java.util.List;

public record TieredTemplateSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TemplateSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
