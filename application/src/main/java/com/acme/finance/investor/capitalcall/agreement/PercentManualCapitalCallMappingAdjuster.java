package com.acme.finance.investor.capitalcall.agreement;

public record PercentManualCapitalCallMappingAdjuster(double percent) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
