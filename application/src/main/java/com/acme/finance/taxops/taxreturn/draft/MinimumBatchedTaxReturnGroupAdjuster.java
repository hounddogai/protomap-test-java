package com.acme.finance.taxops.taxreturn.draft;

public record MinimumBatchedTaxReturnGroupAdjuster(double minimum) implements BatchedTaxReturnGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedTaxReturnGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
