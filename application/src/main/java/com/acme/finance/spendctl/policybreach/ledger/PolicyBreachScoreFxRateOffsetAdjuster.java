package com.acme.finance.spendctl.policybreach.ledger;

public record PolicyBreachScoreFxRateOffsetAdjuster(double weight) implements PolicyBreachScoreStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachScore item, double value) {
        return value + item.getFxRate() * weight;
    }
}
