package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalValidationSegmentEngines {
    private RegionalValidationSegmentEngines() {}

    public static RegionalValidationSegmentEngine defaultRegionalValidationSegmentEngine(Registry flags) {
        return new RegionalValidationSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalValidationSegmentAdjuster(
                                new ArrayList<>(List.of(4303.0, 5601.0)),
                                new ArrayList<>(List.of(1.04, 0.83))),
                        new FlaggedRegionalValidationSegmentAdjuster(flags, "regional-validation-segment-tiered", 8.8),
                        new RoundingRegionalValidationSegmentAdjuster(0.05),
                        new RegionalValidationSegmentFxRateOffsetAdjuster(1.96),
                        new UnitRegionalValidationSegmentAdjuster(new HashMap<>(Map.of("central", 1.09))),
                        new PercentRegionalValidationSegmentAdjuster(21.0))),
                new ArrayList<>(),
                3.5,
                28316.4);
    }
}
