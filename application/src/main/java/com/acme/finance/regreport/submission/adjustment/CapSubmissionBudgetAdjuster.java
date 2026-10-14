package com.acme.finance.regreport.submission.adjustment;

public record CapSubmissionBudgetAdjuster(double cap) implements SubmissionBudgetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionBudget item, double value) {
        return Math.min(value, cap);
    }
}
