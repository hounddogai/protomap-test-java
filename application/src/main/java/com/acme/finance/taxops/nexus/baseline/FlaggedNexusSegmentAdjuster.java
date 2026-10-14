package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNexusSegmentAdjuster(Registry flags, String flag, double percent) implements NexusSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NexusSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
