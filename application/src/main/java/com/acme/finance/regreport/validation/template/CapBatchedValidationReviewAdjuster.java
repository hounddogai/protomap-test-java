package com.acme.finance.regreport.validation.template;

public record CapBatchedValidationReviewAdjuster(double cap) implements BatchedValidationReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedValidationReview item, double value) {
        return Math.min(value, cap);
    }
}
