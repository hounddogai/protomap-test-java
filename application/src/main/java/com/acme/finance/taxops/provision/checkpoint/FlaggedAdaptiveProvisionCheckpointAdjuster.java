package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveProvisionCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveProvisionCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveProvisionCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
