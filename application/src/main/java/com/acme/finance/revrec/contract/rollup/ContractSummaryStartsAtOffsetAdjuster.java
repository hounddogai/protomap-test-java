package com.acme.finance.revrec.contract.rollup;

public record ContractSummaryStartsAtOffsetAdjuster(double weight) implements ContractSummaryStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(ContractSummary item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
