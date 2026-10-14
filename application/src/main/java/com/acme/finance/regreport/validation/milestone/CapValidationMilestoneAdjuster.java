package com.acme.finance.regreport.validation.milestone;

public record CapValidationMilestoneAdjuster(double cap) implements ValidationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationMilestone item, double value) {
        return Math.min(value, cap);
    }
}
