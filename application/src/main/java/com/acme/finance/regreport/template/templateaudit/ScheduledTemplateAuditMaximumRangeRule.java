package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateAuditMaximumRangeRule(double min, double max) implements ScheduledTemplateAuditRule {
    @Override
    public List<String> check(ScheduledTemplateAudit item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
