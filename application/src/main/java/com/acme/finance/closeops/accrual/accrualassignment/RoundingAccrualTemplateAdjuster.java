package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualTemplateAdjuster(double step) implements AccrualTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
