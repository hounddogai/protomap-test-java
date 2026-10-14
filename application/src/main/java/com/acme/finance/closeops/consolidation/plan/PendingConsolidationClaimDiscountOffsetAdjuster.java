package com.acme.finance.closeops.consolidation.plan;

public record PendingConsolidationClaimDiscountOffsetAdjuster(
        double weight) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        return value + item.getDiscount() * weight;
    }
}
