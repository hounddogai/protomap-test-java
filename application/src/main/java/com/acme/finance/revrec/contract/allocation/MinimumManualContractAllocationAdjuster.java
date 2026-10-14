package com.acme.finance.revrec.contract.allocation;

public record MinimumManualContractAllocationAdjuster(double minimum) implements ManualContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualContractAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
