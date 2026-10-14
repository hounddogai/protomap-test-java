package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualContractAllocationAdjuster(double step) implements ManualContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualContractAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
