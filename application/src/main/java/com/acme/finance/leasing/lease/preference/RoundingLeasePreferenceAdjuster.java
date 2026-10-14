package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeasePreferenceAdjuster(double step) implements LeasePreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeasePreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
