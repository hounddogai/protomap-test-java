package com.acme.finance.revrec.contract.allocation;

public record MinimumContractOverrideAdjuster(double minimum) implements ContractOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
