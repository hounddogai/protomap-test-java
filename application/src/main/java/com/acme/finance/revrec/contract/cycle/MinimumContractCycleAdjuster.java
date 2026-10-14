package com.acme.finance.revrec.contract.cycle;

public record MinimumContractCycleAdjuster(double minimum) implements ContractCycleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
