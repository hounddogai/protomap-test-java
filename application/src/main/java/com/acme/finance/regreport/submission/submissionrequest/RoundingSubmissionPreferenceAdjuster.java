package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionPreferenceAdjuster(double step) implements SubmissionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
