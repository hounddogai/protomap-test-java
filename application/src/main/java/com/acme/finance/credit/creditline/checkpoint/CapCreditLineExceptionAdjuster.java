package com.acme.finance.credit.creditline.checkpoint;

public record CapCreditLineExceptionAdjuster(double cap) implements CreditLineExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineException item, double value) {
        return Math.min(value, cap);
    }
}
