package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateAssignmentAdjuster(double step) implements TemplateAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
