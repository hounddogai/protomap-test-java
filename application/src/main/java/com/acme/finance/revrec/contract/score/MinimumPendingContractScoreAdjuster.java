package com.acme.finance.revrec.contract.score;

public record MinimumPendingContractScoreAdjuster(double minimum) implements PendingContractScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingContractScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
