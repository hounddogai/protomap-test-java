package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingNavExceptionAdjuster(double step) implements PendingNavExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingNavException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
