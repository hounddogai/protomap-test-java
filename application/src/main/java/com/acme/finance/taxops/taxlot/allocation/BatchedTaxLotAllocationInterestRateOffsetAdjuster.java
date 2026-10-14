package com.acme.finance.taxops.taxlot.allocation;

public record BatchedTaxLotAllocationInterestRateOffsetAdjuster(
        double weight) implements BatchedTaxLotAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(BatchedTaxLotAllocation item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
