package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveJournalAdjustmentEngines {
    private AdaptiveJournalAdjustmentEngines() {}

    public static AdaptiveJournalAdjustmentEngine defaultAdaptiveJournalAdjustmentEngine(Registry flags) {
        return new AdaptiveJournalAdjustmentEngine(
                new ArrayList<>(List.of(
                        new UnitAdaptiveJournalAdjustmentAdjuster(new HashMap<>(Map.of("south", 1.15, "north", 1.28))),
                        new FlaggedAdaptiveJournalAdjustmentAdjuster(flags, "adaptive-journal-adjustment-strict", -3.8),
                        new RoundingAdaptiveJournalAdjustmentAdjuster(0.05))),
                new ArrayList<>(),
                4.3,
                42648.7);
    }
}
