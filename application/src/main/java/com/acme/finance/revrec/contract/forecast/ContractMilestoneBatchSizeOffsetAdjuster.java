package com.acme.finance.revrec.contract.forecast;

public record ContractMilestoneBatchSizeOffsetAdjuster(double weight) implements ContractMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ContractMilestone item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
