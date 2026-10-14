package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantBundleAdjuster(double step) implements CovenantBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
