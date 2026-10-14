package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnOverrideAdjuster(double step) implements TaxReturnOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
