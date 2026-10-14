package com.acme.finance.regreport.template.notice;

import java.util.Map;

public record LabelManualTemplateItemAdjuster(Map<String, Double> factors) implements ManualTemplateItemAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualTemplateItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
