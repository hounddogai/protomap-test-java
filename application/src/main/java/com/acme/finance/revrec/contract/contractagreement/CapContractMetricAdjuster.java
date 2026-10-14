package com.acme.finance.revrec.contract.contractagreement;

public record CapContractMetricAdjuster(double cap) implements ContractMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        return Math.min(value, cap);
    }
}
