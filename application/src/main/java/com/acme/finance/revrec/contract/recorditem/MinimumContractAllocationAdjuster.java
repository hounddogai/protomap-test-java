package com.acme.finance.revrec.contract.recorditem;

public record MinimumContractAllocationAdjuster(double minimum) implements ContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
