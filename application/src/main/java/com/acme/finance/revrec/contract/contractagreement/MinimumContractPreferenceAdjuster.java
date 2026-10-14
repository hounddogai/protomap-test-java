package com.acme.finance.revrec.contract.contractagreement;

public record MinimumContractPreferenceAdjuster(double minimum) implements ContractPreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
