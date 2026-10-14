package com.acme.finance.revrec.contract.forecast;

public record PercentContractTargetAdjuster(double percent) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
