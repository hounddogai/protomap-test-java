package com.acme.finance.taxops.taxreturn.group;

public record TaxReturnSlotInterestRateOffsetAdjuster(double weight) implements TaxReturnSlotStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(TaxReturnSlot item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
