package com.acme.finance.revrec.billing.allocation;

public record BillingAllocationScoreOffsetAdjuster(double weight) implements BillingAllocationStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BillingAllocation item, double value) {
        return value + item.getScore() * weight;
    }
}
