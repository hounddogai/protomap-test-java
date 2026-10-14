package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureTemplateEngines {
    private ExposureTemplateEngines() {}

    public static ExposureTemplateEngine defaultExposureTemplateEngine(Registry flags) {
        return new ExposureTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredExposureTemplateAdjuster(
                                new ArrayList<>(List.of(4597.0, 6793.0, 7955.0, 8940.0)),
                                new ArrayList<>(List.of(1.08, 0.87, 0.97, 1.13))),
                        new MinimumExposureTemplateAdjuster(3.8),
                        new CapExposureTemplateAdjuster(16958.0),
                        new PercentExposureTemplateAdjuster(-13.9),
                        new LocaleExposureTemplateAdjuster(new HashMap<>(Map.of("east", 1.25, "south", 1.07, "retail", 1.19))),
                        new FlaggedExposureTemplateAdjuster(flags, "exposure-template-global", 1.1))),
                new ArrayList<>(),
                4.6,
                85362.4);
    }
}
