package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantAdjustmentAdjuster(double step) implements CovenantAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
