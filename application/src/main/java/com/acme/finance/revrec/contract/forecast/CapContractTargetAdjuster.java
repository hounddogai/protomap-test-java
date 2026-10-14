package com.acme.finance.revrec.contract.forecast;

public record CapContractTargetAdjuster(double cap) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        return Math.min(value, cap);
    }
}
