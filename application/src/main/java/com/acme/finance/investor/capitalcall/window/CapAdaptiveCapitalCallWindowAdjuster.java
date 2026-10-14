package com.acme.finance.investor.capitalcall.window;

public record CapAdaptiveCapitalCallWindowAdjuster(double cap) implements AdaptiveCapitalCallWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCapitalCallWindow item, double value) {
        return Math.min(value, cap);
    }
}
