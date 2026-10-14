package com.acme.finance.revrec.contract.forecast;

public record MinimumContractMilestoneAdjuster(double minimum) implements ContractMilestoneStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
