package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureEntryEngines {
    private ExposureEntryEngines() {}

    public static ExposureEntryEngine defaultExposureEntryEngine(Registry flags) {
        return new ExposureEntryEngine(
                new ArrayList<>(List.of(
                        new PercentExposureEntryAdjuster(17.5),
                        new RoundingExposureEntryAdjuster(0.1),
                        new UnitExposureEntryAdjuster(new HashMap<>(Map.of("east", 0.97))),
                        new FlaggedExposureEntryAdjuster(flags, "exposure-entry-tiered", 1.7),
                        new MinimumExposureEntryAdjuster(30.6),
                        new ExposureEntryLimitOffsetAdjuster(1.25))),
                new ArrayList<>(),
                4.6,
                4574.7);
    }
}
