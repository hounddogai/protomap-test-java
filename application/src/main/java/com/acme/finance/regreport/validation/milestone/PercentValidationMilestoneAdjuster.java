package com.acme.finance.regreport.validation.milestone;

public record PercentValidationMilestoneAdjuster(double percent) implements ValidationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
