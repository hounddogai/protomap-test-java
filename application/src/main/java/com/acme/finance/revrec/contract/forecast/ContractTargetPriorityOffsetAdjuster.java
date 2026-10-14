package com.acme.finance.revrec.contract.forecast;

public record ContractTargetPriorityOffsetAdjuster(double weight) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
