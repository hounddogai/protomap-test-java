package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnEntryAdjuster(double step) implements StatutoryReturnEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
