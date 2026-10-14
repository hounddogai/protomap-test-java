package com.acme.finance.regreport.template.assignment;

public record CapTemplateMilestoneAdjuster(double cap) implements TemplateMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateMilestone item, double value) {
        return Math.min(value, cap);
    }
}
