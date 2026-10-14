package com.acme.finance.revrec.contract.rollup;

public record MinimumContractRollupAdjuster(double minimum) implements ContractRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
