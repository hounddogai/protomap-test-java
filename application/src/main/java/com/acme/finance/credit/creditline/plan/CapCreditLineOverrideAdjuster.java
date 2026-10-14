package com.acme.finance.credit.creditline.plan;

public record CapCreditLineOverrideAdjuster(double cap) implements CreditLineOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineOverride item, double value) {
        return Math.min(value, cap);
    }
}
