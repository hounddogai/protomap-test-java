package com.acme.finance.credit.creditline.plan;

public record CapCreditLineProfileAdjuster(double cap) implements CreditLineProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineProfile item, double value) {
        return Math.min(value, cap);
    }
}
