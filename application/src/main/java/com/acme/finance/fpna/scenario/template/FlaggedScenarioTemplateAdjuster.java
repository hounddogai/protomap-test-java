package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
