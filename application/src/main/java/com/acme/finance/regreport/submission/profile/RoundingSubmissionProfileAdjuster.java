package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionProfileAdjuster(double step) implements SubmissionProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
