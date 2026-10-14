package com.acme.finance.regreport.validation.milestone;

public record MinimumValidationMilestoneAdjuster(double minimum) implements ValidationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
