package com.acme.finance.regreport.submission.summary;

public record PercentSubmissionReviewAdjuster(double percent) implements SubmissionReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
