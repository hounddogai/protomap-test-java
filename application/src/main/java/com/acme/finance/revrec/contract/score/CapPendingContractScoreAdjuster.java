package com.acme.finance.revrec.contract.score;

public record CapPendingContractScoreAdjuster(double cap) implements PendingContractScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingContractScore item, double value) {
        return Math.min(value, cap);
    }
}
