package com.acme.finance.regreport.template.templateaudit;

public record PercentScheduledTemplateAuditAdjuster(double percent) implements ScheduledTemplateAuditFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledTemplateAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
