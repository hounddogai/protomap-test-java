package com.acme.finance.credit.creditline.group;

public record CapCreditLineWindowAdjuster(double cap) implements CreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineWindow item, double value) {
        return Math.min(value, cap);
    }
}
