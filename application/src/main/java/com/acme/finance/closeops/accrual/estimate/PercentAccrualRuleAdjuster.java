package com.acme.finance.closeops.accrual.estimate;

public record PercentAccrualRuleAdjuster(double percent) implements AccrualRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
