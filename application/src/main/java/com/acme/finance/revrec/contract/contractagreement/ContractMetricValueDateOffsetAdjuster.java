package com.acme.finance.revrec.contract.contractagreement;

public record ContractMetricValueDateOffsetAdjuster(double weight) implements ContractMetricModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
