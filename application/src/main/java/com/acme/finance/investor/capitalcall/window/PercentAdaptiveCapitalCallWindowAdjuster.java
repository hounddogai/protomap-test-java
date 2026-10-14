package com.acme.finance.investor.capitalcall.window;

public record PercentAdaptiveCapitalCallWindowAdjuster(double percent) implements AdaptiveCapitalCallWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveCapitalCallWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
