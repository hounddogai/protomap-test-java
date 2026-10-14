package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalTaxReturnAdjustmentAdjuster(double step) implements RegionalTaxReturnAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalTaxReturnAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
