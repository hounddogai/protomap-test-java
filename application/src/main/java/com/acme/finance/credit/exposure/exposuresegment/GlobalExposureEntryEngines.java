package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalExposureEntryEngines {
    private GlobalExposureEntryEngines() {}

    public static GlobalExposureEntryEngine defaultGlobalExposureEntryEngine() {
        return new GlobalExposureEntryEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalExposureEntryAdjuster(-0.3),
                        new TieredGlobalExposureEntryAdjuster(
                                new ArrayList<>(List.of(4019.0, 6469.0, 6910.0)),
                                new ArrayList<>(List.of(1.16, 1.13, 1.14))),
                        new GlobalExposureEntryInterestRateOffsetAdjuster(0.91),
                        new CountryGlobalExposureEntryAdjuster(new HashMap<>(Map.of("online", 1.07))),
                        new RoundingGlobalExposureEntryAdjuster(1.0))),
                new ArrayList<>(),
                1.2,
                42412.3);
    }
}
