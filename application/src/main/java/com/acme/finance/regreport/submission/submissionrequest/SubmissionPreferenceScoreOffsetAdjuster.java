package com.acme.finance.regreport.submission.submissionrequest;

public record SubmissionPreferenceScoreOffsetAdjuster(double weight) implements SubmissionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(SubmissionPreference item, double value) {
        return value + item.getScore() * weight;
    }
}
