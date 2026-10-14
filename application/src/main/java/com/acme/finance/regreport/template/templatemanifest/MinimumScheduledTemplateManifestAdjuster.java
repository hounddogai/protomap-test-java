package com.acme.finance.regreport.template.templatemanifest;

public record MinimumScheduledTemplateManifestAdjuster(double minimum) implements ScheduledTemplateManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledTemplateManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
