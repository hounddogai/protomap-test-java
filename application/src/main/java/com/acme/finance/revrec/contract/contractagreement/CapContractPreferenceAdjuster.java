package com.acme.finance.revrec.contract.contractagreement;

public record CapContractPreferenceAdjuster(double cap) implements ContractPreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractPreference item, double value) {
        return Math.min(value, cap);
    }
}
