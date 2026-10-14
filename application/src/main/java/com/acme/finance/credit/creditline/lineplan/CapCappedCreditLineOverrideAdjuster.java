package com.acme.finance.credit.creditline.lineplan;

public record CapCappedCreditLineOverrideAdjuster(double cap) implements CappedCreditLineOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedCreditLineOverride item, double value) {
        return Math.min(value, cap);
    }
}
