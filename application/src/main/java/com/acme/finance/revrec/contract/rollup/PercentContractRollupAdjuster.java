package com.acme.finance.revrec.contract.rollup;

public record PercentContractRollupAdjuster(double percent) implements ContractRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
