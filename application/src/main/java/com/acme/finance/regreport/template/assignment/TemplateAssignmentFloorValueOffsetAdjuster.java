package com.acme.finance.regreport.template.assignment;

public record TemplateAssignmentFloorValueOffsetAdjuster(double weight) implements TemplateAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(TemplateAssignment item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
