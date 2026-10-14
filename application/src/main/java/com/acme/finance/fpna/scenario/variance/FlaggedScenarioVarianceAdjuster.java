package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
