package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveJournalAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveJournalAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveJournalAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
