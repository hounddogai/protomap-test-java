package com.acme.finance.credit.creditline.budget;

public record CapPrimaryCreditLineWindowAdjuster(double cap) implements PrimaryCreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryCreditLineWindow item, double value) {
        return Math.min(value, cap);
    }
}
