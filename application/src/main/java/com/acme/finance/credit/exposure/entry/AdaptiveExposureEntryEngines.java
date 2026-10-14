package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveExposureEntryEngines {
    private AdaptiveExposureEntryEngines() {}

    public static AdaptiveExposureEntryEngine defaultAdaptiveExposureEntryEngine(Registry flags) {
        return new AdaptiveExposureEntryEngine(
                new ArrayList<>(List.of(
                        new UnitAdaptiveExposureEntryAdjuster(new HashMap<>(Map.of("central", 0.88))),
                        new CapAdaptiveExposureEntryAdjuster(23453.0),
                        new AdaptiveExposureEntryCreatedAtOffsetAdjuster(1.04),
                        new RoundingAdaptiveExposureEntryAdjuster(0.05),
                        new FlaggedAdaptiveExposureEntryAdjuster(flags, "adaptive-exposure-entry-seasonal", -4.4))),
                new ArrayList<>(),
                0.4,
                70395.2);
    }
}
