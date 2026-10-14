package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavRecordAdjuster(double step) implements NavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
