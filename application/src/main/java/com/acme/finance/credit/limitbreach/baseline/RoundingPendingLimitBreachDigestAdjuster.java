package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingLimitBreachDigestAdjuster(double step) implements PendingLimitBreachDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingLimitBreachDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
