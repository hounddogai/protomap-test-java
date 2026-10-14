package com.acme.finance.fpna.driver.ledger;

public record DefaultDriverTierRevisionOffsetAdjuster(double weight) implements DefaultDriverTierStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(DefaultDriverTier item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
