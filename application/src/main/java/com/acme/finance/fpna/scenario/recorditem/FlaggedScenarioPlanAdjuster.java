package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioPlanAdjuster(Registry flags, String flag, double percent) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
