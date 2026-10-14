package com.acme.finance.revrec.contract.recorditem;

public record ContractAllocationUpdatedAtOffsetAdjuster(double weight) implements ContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ContractAllocation item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
