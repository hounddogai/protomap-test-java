package com.acme.finance.revrec.contract.rollup;

public record CapContractSummaryAdjuster(double cap) implements ContractSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractSummary item, double value) {
        return Math.min(value, cap);
    }
}
