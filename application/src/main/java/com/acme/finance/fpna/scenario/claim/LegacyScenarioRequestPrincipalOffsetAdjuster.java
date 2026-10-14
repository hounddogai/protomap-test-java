package com.acme.finance.fpna.scenario.claim;

public record LegacyScenarioRequestPrincipalOffsetAdjuster(double weight) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
