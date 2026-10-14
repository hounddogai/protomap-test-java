package com.acme.finance.regreport.submission.adjustment;

public record MinimumSubmissionBudgetAdjuster(double minimum) implements SubmissionBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
