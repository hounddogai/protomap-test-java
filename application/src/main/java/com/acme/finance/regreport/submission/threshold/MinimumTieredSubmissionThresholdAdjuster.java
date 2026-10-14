package com.acme.finance.regreport.submission.threshold;

public record MinimumTieredSubmissionThresholdAdjuster(double minimum) implements TieredSubmissionThresholdModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredSubmissionThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
