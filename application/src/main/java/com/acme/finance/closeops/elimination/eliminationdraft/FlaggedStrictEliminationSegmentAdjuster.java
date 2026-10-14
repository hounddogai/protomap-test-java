package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictEliminationSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictEliminationSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictEliminationSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
