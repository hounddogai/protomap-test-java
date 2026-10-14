package com.acme.finance.credit.limitbreach.preference;

public record CapLenientLimitBreachPreferenceAdjuster(double cap) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        return Math.min(value, cap);
    }
}
