package com.acme.finance.revrec.contract.agreement;

public record CapContractExceptionAdjuster(double cap) implements ContractExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractException item, double value) {
        return Math.min(value, cap);
    }
}
