package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictRenewalPolicyAdjuster(double step) implements StrictRenewalPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictRenewalPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
