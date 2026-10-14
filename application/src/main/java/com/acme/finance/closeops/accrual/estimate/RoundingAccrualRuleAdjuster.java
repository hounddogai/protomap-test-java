package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualRuleAdjuster(double step) implements AccrualRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
