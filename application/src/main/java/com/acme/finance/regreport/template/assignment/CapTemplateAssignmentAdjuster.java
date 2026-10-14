package com.acme.finance.regreport.template.assignment;

public record CapTemplateAssignmentAdjuster(double cap) implements TemplateAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateAssignment item, double value) {
        return Math.min(value, cap);
    }
}
