package com.acme.finance.regreport.template.profile;

public record CapLenientTemplateMilestoneAdjuster(double cap) implements LenientTemplateMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientTemplateMilestone item, double value) {
        return Math.min(value, cap);
    }
}
