package com.acme.finance.fpna.scenario.estimate;

public record PercentScenarioQuotaAdjuster(double percent) implements ScenarioQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
