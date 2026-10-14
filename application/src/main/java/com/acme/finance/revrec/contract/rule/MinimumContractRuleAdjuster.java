package com.acme.finance.revrec.contract.rule;

public record MinimumContractRuleAdjuster(double minimum) implements ContractRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
