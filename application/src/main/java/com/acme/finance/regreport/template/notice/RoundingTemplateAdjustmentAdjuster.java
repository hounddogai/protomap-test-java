package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateAdjustmentAdjuster(double step) implements TemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
