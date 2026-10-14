package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateEntryAdjuster(double step) implements TemplateEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
