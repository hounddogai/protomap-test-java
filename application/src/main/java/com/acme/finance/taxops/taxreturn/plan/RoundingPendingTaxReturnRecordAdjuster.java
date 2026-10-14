package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingTaxReturnRecordAdjuster(double step) implements PendingTaxReturnRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingTaxReturnRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
