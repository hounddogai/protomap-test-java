package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantMappingAdjuster(double step) implements CovenantMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
