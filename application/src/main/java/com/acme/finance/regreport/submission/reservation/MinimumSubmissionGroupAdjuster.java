package com.acme.finance.regreport.submission.reservation;

public record MinimumSubmissionGroupAdjuster(double minimum) implements SubmissionGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
