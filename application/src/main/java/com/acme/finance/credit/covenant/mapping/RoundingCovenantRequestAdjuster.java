package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantRequestAdjuster(double step) implements CovenantRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
