package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingProvisionPreferenceAdjuster(double step) implements RollingProvisionPreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingProvisionPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
