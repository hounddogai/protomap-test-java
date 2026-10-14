package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledTemplateManifestAdjuster(double step) implements ScheduledTemplateManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledTemplateManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
