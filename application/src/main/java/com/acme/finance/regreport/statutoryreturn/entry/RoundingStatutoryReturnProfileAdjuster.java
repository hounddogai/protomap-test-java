package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnProfileAdjuster(double step) implements StatutoryReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
