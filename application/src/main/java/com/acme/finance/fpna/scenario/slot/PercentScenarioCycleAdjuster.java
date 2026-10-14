package com.acme.finance.fpna.scenario.slot;

public record PercentScenarioCycleAdjuster(double percent) implements ScenarioCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
