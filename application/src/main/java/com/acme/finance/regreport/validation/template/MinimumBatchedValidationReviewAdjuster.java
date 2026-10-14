package com.acme.finance.regreport.validation.template;

public record MinimumBatchedValidationReviewAdjuster(double minimum) implements BatchedValidationReviewModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedValidationReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
