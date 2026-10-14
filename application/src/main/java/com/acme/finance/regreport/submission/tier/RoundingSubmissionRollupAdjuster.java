package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionRollupAdjuster(double step) implements SubmissionRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
