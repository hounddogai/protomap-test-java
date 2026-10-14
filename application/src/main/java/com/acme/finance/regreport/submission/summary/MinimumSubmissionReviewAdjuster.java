package com.acme.finance.regreport.submission.summary;

public record MinimumSubmissionReviewAdjuster(double minimum) implements SubmissionReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
