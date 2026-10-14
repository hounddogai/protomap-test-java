package com.acme.finance.spendctl.approvalchain.batch;

public record ApprovalChainMappingQuantityOffsetAdjuster(double weight) implements ApprovalChainMappingModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainMapping item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
