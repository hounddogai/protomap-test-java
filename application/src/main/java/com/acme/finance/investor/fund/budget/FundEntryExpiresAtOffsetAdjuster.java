package com.acme.finance.investor.fund.budget;

public record FundEntryExpiresAtOffsetAdjuster(double weight) implements FundEntryStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(FundEntry item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
