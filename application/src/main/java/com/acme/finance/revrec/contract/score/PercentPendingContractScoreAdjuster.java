package com.acme.finance.revrec.contract.score;

public record PercentPendingContractScoreAdjuster(double percent) implements PendingContractScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingContractScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
