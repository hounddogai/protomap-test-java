package com.acme.finance.regreport.template.templateaudit;

public record CapScheduledTemplateAuditAdjuster(double cap) implements ScheduledTemplateAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledTemplateAudit item, double value) {
        return Math.min(value, cap);
    }
}
