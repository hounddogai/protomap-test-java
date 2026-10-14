package com.acme.finance.fpna.scenario.ledger;

public record CappedScenarioSummaryRetriesOffsetAdjuster(double weight) implements CappedScenarioSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CappedScenarioSummary item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
