package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNexusEstimateAdjuster(Registry flags, String flag, double percent) implements NexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NexusEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
