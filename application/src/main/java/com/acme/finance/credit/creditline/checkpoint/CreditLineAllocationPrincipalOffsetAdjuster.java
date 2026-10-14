package com.acme.finance.credit.creditline.checkpoint;

public record CreditLineAllocationPrincipalOffsetAdjuster(double weight) implements CreditLineAllocationStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(CreditLineAllocation item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
