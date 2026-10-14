package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateSummaryAdjuster(double step) implements TemplateSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
