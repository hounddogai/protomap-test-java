package com.acme.finance.revrec.contract.agreement;

public record CapContractSegmentAdjuster(double cap) implements ContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractSegment item, double value) {
        return Math.min(value, cap);
    }
}
