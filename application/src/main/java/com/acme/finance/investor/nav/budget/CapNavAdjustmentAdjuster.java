package com.acme.finance.investor.nav.budget;

public record CapNavAdjustmentAdjuster(double cap) implements NavAdjustmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
