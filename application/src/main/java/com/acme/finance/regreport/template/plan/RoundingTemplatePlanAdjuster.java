package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplatePlanAdjuster(double step) implements TemplatePlanModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplatePlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
