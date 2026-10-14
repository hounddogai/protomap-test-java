package com.acme.finance.investor.capitalcall.agreement;

public record MinimumManualCapitalCallMappingAdjuster(double minimum) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
