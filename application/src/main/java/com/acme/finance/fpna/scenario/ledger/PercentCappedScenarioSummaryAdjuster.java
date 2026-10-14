package com.acme.finance.fpna.scenario.ledger;

public record PercentCappedScenarioSummaryAdjuster(double percent) implements CappedScenarioSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedScenarioSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
