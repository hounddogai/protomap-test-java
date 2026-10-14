package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionSummaryAdjuster(double step) implements SubmissionSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
