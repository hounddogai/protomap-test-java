package com.acme.finance.regreport.template.templatemanifest;

public record PercentScheduledTemplateManifestAdjuster(double percent) implements ScheduledTemplateManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledTemplateManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
