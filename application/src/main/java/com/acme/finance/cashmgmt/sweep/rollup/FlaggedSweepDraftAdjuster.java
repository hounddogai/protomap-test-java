package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSweepDraftAdjuster(Registry flags, String flag, double percent) implements SweepDraftModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SweepDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
