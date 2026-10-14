package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionSlotAdjuster(double step) implements SubmissionSlotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
