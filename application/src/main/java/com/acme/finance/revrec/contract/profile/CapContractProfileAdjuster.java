package com.acme.finance.revrec.contract.profile;

public record CapContractProfileAdjuster(double cap) implements ContractProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractProfile item, double value) {
        return Math.min(value, cap);
    }
}
