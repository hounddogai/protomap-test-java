package com.acme.finance.fpna.scenario.allocation;

public record PercentScenarioAllocationAdjuster(double percent) implements ScenarioAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
