package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionBaselineAdjuster(double step) implements SubmissionBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
