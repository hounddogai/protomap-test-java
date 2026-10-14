package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioExceptionStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
