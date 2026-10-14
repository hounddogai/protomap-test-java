package com.acme.finance.regreport.template.notice;

import java.util.Map;

public record CategoryTemplateSnapshotAdjuster(Map<String, Double> factors) implements TemplateSnapshotModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(TemplateSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
