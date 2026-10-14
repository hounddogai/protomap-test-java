package com.acme.finance.investor.capitalcall.agreement;

public record CapManualCapitalCallMappingAdjuster(double cap) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        return Math.min(value, cap);
    }
}
