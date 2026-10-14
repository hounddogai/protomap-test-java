package com.acme.finance.regreport.template.templateaudit;

import java.util.Map;

public record LabelScheduledTemplateAuditAdjuster(Map<String, Double> factors) implements ScheduledTemplateAuditFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledTemplateAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
