package com.acme.finance.fpna.scenario.ledger;

public record CapCappedScenarioSummaryAdjuster(double cap) implements CappedScenarioSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedScenarioSummary item, double value) {
        return Math.min(value, cap);
    }
}
