package com.acme.finance.investor.commitment.allocation;

public record CommitmentAllocationTaxRateOffsetAdjuster(double weight) implements CommitmentAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(CommitmentAllocation item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
