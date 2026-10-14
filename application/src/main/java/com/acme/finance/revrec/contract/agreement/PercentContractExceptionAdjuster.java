package com.acme.finance.revrec.contract.agreement;

public record PercentContractExceptionAdjuster(double percent) implements ContractExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
