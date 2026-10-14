package com.acme.finance.revrec.contract.agreement;

public record PercentContractGroupAdjuster(double percent) implements ContractGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
