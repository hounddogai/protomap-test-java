package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredSubmissionThresholdAdjuster(double step) implements TieredSubmissionThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredSubmissionThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
