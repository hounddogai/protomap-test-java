package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
