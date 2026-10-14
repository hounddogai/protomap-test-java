package com.acme.finance.revrec.contract.allocation;

public record CapContractOverrideAdjuster(double cap) implements ContractOverrideModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractOverride item, double value) {
        return Math.min(value, cap);
    }
}
