package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalTaxReturnProfileAdjuster(double step) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
