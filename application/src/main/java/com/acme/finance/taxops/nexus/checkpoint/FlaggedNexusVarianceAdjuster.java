package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNexusVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements NexusVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NexusVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
