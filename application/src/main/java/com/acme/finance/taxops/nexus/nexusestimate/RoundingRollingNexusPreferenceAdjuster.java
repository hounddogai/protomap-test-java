package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingNexusPreferenceAdjuster(double step) implements RollingNexusPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingNexusPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
