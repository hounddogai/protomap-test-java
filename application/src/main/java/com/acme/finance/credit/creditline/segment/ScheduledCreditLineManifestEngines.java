package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCreditLineManifestEngines {
    private ScheduledCreditLineManifestEngines() {}

    public static ScheduledCreditLineManifestEngine defaultScheduledCreditLineManifestEngine(Registry flags) {
        return new ScheduledCreditLineManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledCreditLineManifestAdjuster(flags, "scheduled-credit-line-manifest-lenient", 3.7),
                        new ScheduledCreditLineManifestThresholdOffsetAdjuster(1.79),
                        new LabelScheduledCreditLineManifestAdjuster(new HashMap<>(Map.of("west", 1.26, "north", 1.35))),
                        new CapScheduledCreditLineManifestAdjuster(27401.0))),
                new ArrayList<>(),
                0.2,
                91733.9);
    }
}
