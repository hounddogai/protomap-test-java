package com.acme.finance.credit.creditline.quota;

public record CapCreditLineTargetAdjuster(double cap) implements CreditLineTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineTarget item, double value) {
        return Math.min(value, cap);
    }
}
