package com.acme.finance.credit.creditline.group;

public record CapCreditLineVarianceAdjuster(double cap) implements CreditLineVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineVariance item, double value) {
        return Math.min(value, cap);
    }
}
