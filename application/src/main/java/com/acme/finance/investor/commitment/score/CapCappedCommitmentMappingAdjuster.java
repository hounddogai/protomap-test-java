package com.acme.finance.investor.commitment.score;

public record CapCappedCommitmentMappingAdjuster(double cap) implements CappedCommitmentMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedCommitmentMapping item, double value) {
        return Math.min(value, cap);
    }
}
