package com.acme.finance.regreport.submission.milestone;

public record MinimumSubmissionTemplateAdjuster(double minimum) implements SubmissionTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
