package com.acme.finance.taxops.taxreturn.draft;

public record CapBatchedTaxReturnGroupAdjuster(double cap) implements BatchedTaxReturnGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedTaxReturnGroup item, double value) {
        return Math.min(value, cap);
    }
}
