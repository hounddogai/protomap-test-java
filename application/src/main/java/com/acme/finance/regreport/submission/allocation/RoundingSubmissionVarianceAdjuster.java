package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionVarianceAdjuster(double step) implements SubmissionVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
