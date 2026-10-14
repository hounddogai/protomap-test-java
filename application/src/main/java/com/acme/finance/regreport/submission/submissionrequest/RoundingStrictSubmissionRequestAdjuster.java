package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictSubmissionRequestAdjuster(double step) implements StrictSubmissionRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictSubmissionRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
