package com.acme.finance.closeops.accrual.estimate;

public record CapAccrualRuleAdjuster(double cap) implements AccrualRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualRule item, double value) {
        return Math.min(value, cap);
    }
}
