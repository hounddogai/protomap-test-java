package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackSubmissionOverrideAdjuster(double step) implements FallbackSubmissionOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackSubmissionOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
