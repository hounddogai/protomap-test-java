package com.acme.finance.revrec.contract.rollup;

public record PercentContractSummaryAdjuster(double percent) implements ContractSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
