package com.acme.finance.regreport.submission.adjustment;

import java.util.List;

public record TieredSubmissionBudgetAdjuster(List<Double> bounds, List<Double> rates) implements SubmissionBudgetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SubmissionBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
