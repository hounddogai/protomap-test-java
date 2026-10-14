package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantScoreAdjuster(double step) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
