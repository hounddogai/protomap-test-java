package com.acme.finance.closeops.consolidation.allocation;

public record FallbackConsolidationAllocationApprovalLimitOffsetAdjuster(
        double weight) implements FallbackConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(FallbackConsolidationAllocation item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
