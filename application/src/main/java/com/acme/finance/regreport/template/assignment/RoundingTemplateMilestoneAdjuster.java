package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateMilestoneAdjuster(double step) implements TemplateMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
