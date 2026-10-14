package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplatePreferenceAdjuster(double step) implements TemplatePreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplatePreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
