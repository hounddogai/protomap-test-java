package com.acme.finance.investor.commitment.mapping;

public record CapGlobalCommitmentMappingAdjuster(double cap) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        return Math.min(value, cap);
    }
}
