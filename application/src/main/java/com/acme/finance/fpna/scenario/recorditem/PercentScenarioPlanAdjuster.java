package com.acme.finance.fpna.scenario.recorditem;

public record PercentScenarioPlanAdjuster(double percent) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
