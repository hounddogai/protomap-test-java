package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualRatingEntryEngines {
    private ManualRatingEntryEngines() {}

    public static ManualRatingEntryEngine defaultManualRatingEntryEngine(Registry flags) {
        return new ManualRatingEntryEngine(
                new ArrayList<>(List.of(
                        new TieredManualRatingEntryAdjuster(
                                new ArrayList<>(List.of(3253.0, 7119.0)),
                                new ArrayList<>(List.of(1.16, 1.13))),
                        new CapManualRatingEntryAdjuster(3449.0),
                        new NameManualRatingEntryAdjuster(new HashMap<>(Map.of("north", 1.18, "central", 0.77))),
                        new FlaggedManualRatingEntryAdjuster(flags, "manual-rating-entry-regional", -7.3),
                        new MinimumManualRatingEntryAdjuster(20.8))),
                new ArrayList<>(),
                3.0,
                50326.8);
    }
}
