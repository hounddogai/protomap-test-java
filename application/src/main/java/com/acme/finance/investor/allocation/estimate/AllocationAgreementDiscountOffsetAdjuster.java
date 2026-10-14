package com.acme.finance.investor.allocation.estimate;

public record AllocationAgreementDiscountOffsetAdjuster(double weight) implements AllocationAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(AllocationAgreement item, double value) {
        return value + item.getDiscount() * weight;
    }
}
