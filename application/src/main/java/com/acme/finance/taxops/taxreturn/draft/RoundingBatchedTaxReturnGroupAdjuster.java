package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedTaxReturnGroupAdjuster(double step) implements BatchedTaxReturnGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedTaxReturnGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
