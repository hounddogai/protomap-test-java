package com.acme.finance.revrec.contract.agreement;

public record MinimumContractGroupAdjuster(double minimum) implements ContractGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
