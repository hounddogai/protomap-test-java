package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractAllocationAdjuster(double step) implements ContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
