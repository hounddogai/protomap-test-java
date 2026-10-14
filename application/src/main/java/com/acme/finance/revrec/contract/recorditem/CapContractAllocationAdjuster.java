package com.acme.finance.revrec.contract.recorditem;

public record CapContractAllocationAdjuster(double cap) implements ContractAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractAllocation item, double value) {
        return Math.min(value, cap);
    }
}
