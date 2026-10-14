package com.acme.finance.revrec.contract.rollup;

public record SeasonalContractAllocationApprovalLimitOffsetAdjuster(
        double weight) implements SeasonalContractAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(SeasonalContractAllocation item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
