package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledValidationClaimAdjuster(double step) implements ScheduledValidationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledValidationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
