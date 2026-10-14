package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackTemplateRecordAdjuster(double step) implements FallbackTemplateRecordModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackTemplateRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
